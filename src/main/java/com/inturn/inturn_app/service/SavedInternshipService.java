package com.inturn.inturn_app.service;

import com.inturn.inturn_app.dto.request.SavedInternshipRequest;
import com.inturn.inturn_app.dto.response.InternshipResponse;
import com.inturn.inturn_app.dto.response.SavedInternshipResponse;
import com.inturn.inturn_app.entities.Internship;
import com.inturn.inturn_app.entities.SavedInternship;
import com.inturn.inturn_app.entities.Student;
import com.inturn.inturn_app.entities.embeddable.SavedInternshipId;
import com.inturn.inturn_app.exception.InvalidRequestException;
import com.inturn.inturn_app.exception.ResourceNotFoundException;
import com.inturn.inturn_app.repositories.InternshipRepository;
import com.inturn.inturn_app.repositories.SavedInternshipRepository;
import com.inturn.inturn_app.repositories.StudentRepository;
import com.inturn.inturn_app.security.AuthenticationHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class SavedInternshipService {
    
    private final SavedInternshipRepository savedInternshipRepository;
    private final StudentRepository studentRepository;
    private final InternshipRepository internshipRepository;
    private final InternshipService internshipService;
    private final AuthenticationHelper authHelper;

    @Transactional
    public SavedInternshipResponse saveInternship(SavedInternshipRequest savedInternshipRequest) {
        Long studentId = savedInternshipRequest.getStudentId();

        authHelper.verifyStudentOwnership(studentId);
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", studentId));

        Long internshipId = savedInternshipRequest.getInternshipId();
        Internship internship = internshipRepository.findById(internshipId)
                .orElseThrow(() -> new ResourceNotFoundException("Internship", "id", internshipId));
        
        if (savedInternshipRepository.existsByStudent_UserIdAndInternship_InternshipId(studentId, internshipId)) {
            throw new InvalidRequestException("Internship is already saved by this student");
        }
        
        SavedInternshipId savedInternshipId = new SavedInternshipId(studentId, internshipId);
        SavedInternship savedInternship = new SavedInternship();
        savedInternship.setId(savedInternshipId);
        savedInternship.setStudent(student);
        savedInternship.setInternship(internship);
        savedInternship.setSavedAt(LocalDateTime.now());
        
        SavedInternship saved = savedInternshipRepository.save(savedInternship);
        return mapToResponse(saved);
    }
    

    public Page<SavedInternshipResponse> getSavedInternships(Long studentId, Pageable pageable) {

        authHelper.verifyStudentOwnership(studentId);
        
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student", "id", studentId);
        }
        return savedInternshipRepository.findByStudent_UserId(studentId, pageable)
                .map(this::mapToResponse);
    }

    @Transactional
    public void removeSavedInternship(Long studentId, Long internshipId) {

        authHelper.verifyStudentOwnership(studentId);
        SavedInternship savedInternship = savedInternshipRepository
                .findByStudent_UserIdAndInternship_InternshipId(studentId, internshipId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "SavedInternship", 
                        "studentId=" + studentId + " and internshipId=" + internshipId, 
                        null));
        
        savedInternshipRepository.delete(savedInternship);
    }
    
    private SavedInternshipResponse mapToResponse(SavedInternship savedInternship) {
        SavedInternshipResponse response = new SavedInternshipResponse();
        response.setStudentId(savedInternship.getStudent().getUserId());
        response.setInternshipId(savedInternship.getInternship().getInternshipId());
        
        InternshipResponse internshipResponse = internshipService.getInternshipById(
                savedInternship.getInternship().getInternshipId());
        response.setInternship(internshipResponse);
        
        return response;
    }
}
