package com.inturn.inturn_app.service;

import com.inturn.inturn_app.dto.request.ApplicationCreateRequest;
import com.inturn.inturn_app.dto.request.ApplicationUpdateRequest;
import com.inturn.inturn_app.dto.response.ApplicationResponse;
import com.inturn.inturn_app.entities.Application;
import com.inturn.inturn_app.entities.Internship;
import com.inturn.inturn_app.entities.Student;
import com.inturn.inturn_app.entities.embeddable.ApplicationId;
import com.inturn.inturn_app.enums.ApplicationStatus;
import com.inturn.inturn_app.exception.DuplicateResourceException;
import com.inturn.inturn_app.exception.ResourceNotFoundException;
import com.inturn.inturn_app.repositories.ApplicationRepository;
import com.inturn.inturn_app.repositories.InternshipRepository;
import com.inturn.inturn_app.repositories.StudentRepository;
import com.inturn.inturn_app.security.AuthenticationHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    
    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final InternshipRepository internshipRepository;
    private final AuthenticationHelper authHelper;

    @Transactional
    public ApplicationResponse createApplication(ApplicationCreateRequest request) {

        authHelper.verifyStudentOwnership(request.getStudentId());
        
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", request.getStudentId()));
        
        Internship internship = internshipRepository.findById(request.getInternshipId())
                .orElseThrow(() -> new ResourceNotFoundException("Internship", "id", request.getInternshipId()));
        
        ApplicationId applicationId = new ApplicationId(request.getStudentId(), request.getInternshipId());
        
        if (applicationRepository.existsById(applicationId)) {
            throw new DuplicateResourceException("Application already exists for this student and internship");
        }
        
        Application application = new Application();
        application.setId(applicationId);
        application.setStudent(student);
        application.setInternship(internship);
        application.setApplicationDate(request.getApplicationDate());
        application.setApplicationStatus(ApplicationStatus.pending);
        
        Application savedApplication = applicationRepository.save(application);
        return mapToResponse(savedApplication);
    }
    


    public ApplicationResponse getApplicationById(Long studentId, Long internshipId) {
        ApplicationId applicationId = new ApplicationId(studentId, internshipId);
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        

        if (authHelper.hasRole(com.inturn.inturn_app.enums.UserType.STUDENT)) {
            authHelper.verifyStudentOwnership(studentId);
        } else if (authHelper.hasRole(com.inturn.inturn_app.enums.UserType.COMPANY)) {
            Long companyId = application.getInternship().getCompany().getUserId();
            authHelper.verifyCompanyOwnership(companyId);
        }
        return mapToResponse(application);
    }
    

    public Page<ApplicationResponse> getAllApplications(Pageable pageable) {
        return applicationRepository.findAll(pageable).map(this::mapToResponse);
    }
    

    public Page<ApplicationResponse> getApplicationsByStudent(Long studentId, Pageable pageable) {

        authHelper.verifyStudentOwnership(studentId);
        
        if(!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student", "id", studentId);
        }

        return applicationRepository.findByStudent_UserId(studentId, pageable).map(this::mapToResponse);
    }
    

    public Page<ApplicationResponse> getApplicationsByInternship(Long internshipId, Pageable pageable) {

        if (!authHelper.hasRole(com.inturn.inturn_app.enums.UserType.COMPANY)) {
            throw new AccessDeniedException("Only companies can view internship applications");
        }
        
        Internship internship = internshipRepository.findById(internshipId)
                .orElseThrow(() -> new ResourceNotFoundException("Internship", "id", internshipId));
        

        authHelper.verifyCompanyOwnership(internship.getCompany().getUserId());

        return applicationRepository.findByInternship_InternshipId(internshipId, pageable).map(this::mapToResponse);
    }
    

    public Page<ApplicationResponse> getApplicationsByStatus(ApplicationStatus status, Pageable pageable) {
        return applicationRepository.findByApplicationStatus(status, pageable).map(this::mapToResponse);
    }
    

    @Transactional
    public ApplicationResponse updateApplicationStatus(Long studentId, Long internshipId, ApplicationUpdateRequest request) {
        ApplicationId applicationId = new ApplicationId(studentId, internshipId);
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        if (!authHelper.hasRole(com.inturn.inturn_app.enums.UserType.COMPANY)) {
            throw new AccessDeniedException("Only companies can update application status");
        }

        authHelper.verifyCompanyOwnership(application.getInternship().getCompany().getUserId());
        
        application.setApplicationStatus(request.getApplicationStatus());
        Application updatedApplication = applicationRepository.save(application);
        return mapToResponse(updatedApplication);
    }
    

    @Transactional
    public void deleteApplication(Long studentId, Long internshipId) {
        authHelper.verifyStudentOwnership(studentId);
        
        ApplicationId applicationId = new ApplicationId(studentId, internshipId);
        if (!applicationRepository.existsById(applicationId)) {
            throw new ResourceNotFoundException("Application not found");
        }
        applicationRepository.deleteById(applicationId);
    }
    
    private ApplicationResponse mapToResponse(Application application) {
        ApplicationResponse response = new ApplicationResponse();
        response.setStudentId(application.getStudent().getUserId());
        response.setStudentName(application.getStudent().getName());
        response.setInternshipId(application.getInternship().getInternshipId());
        response.setInternshipTitle(application.getInternship().getTitle());
        response.setApplicationDate(application.getApplicationDate());
        response.setApplicationStatus(application.getApplicationStatus());
        return response;
    }
}
