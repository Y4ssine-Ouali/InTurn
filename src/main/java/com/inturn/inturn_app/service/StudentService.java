package com.inturn.inturn_app.service;

import com.inturn.inturn_app.dto.request.StudentCreateRequest;
import com.inturn.inturn_app.dto.request.StudentUpdateRequest;
import com.inturn.inturn_app.dto.response.AuthResponse;
import com.inturn.inturn_app.dto.response.StudentResponse;
import com.inturn.inturn_app.security.AuthenticationHelper;
import com.inturn.inturn_app.security.JwtUtil;
import com.inturn.inturn_app.entities.Student;
import com.inturn.inturn_app.enums.UserType;
import com.inturn.inturn_app.exception.DuplicateResourceException;
import com.inturn.inturn_app.exception.ResourceNotFoundException;
import com.inturn.inturn_app.repositories.StudentRepository;
import com.inturn.inturn_app.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor

public class StudentService {
    
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationHelper authHelper;
    

    @Transactional
    public AuthResponse createStudent(StudentCreateRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("User", "email", request.getEmail());
        }
        
        Student student = new Student();
        student.setPassword(passwordEncoder.encode(request.getPassword()));
        student.setEmail(request.getEmail());
        student.setName(request.getName());
        student.setAbout(request.getAbout());
        student.setUserType(UserType.STUDENT);
        student.setProfilePictureUrl(request.getProfilePictureUrl());
        student.setCity(request.getCity());
        student.setGovernorate(request.getGovernorate());
        student.setOpenToWork(request.getOpenToWork());
        student.setCvFile(request.getCvFile());
        
        Student savedStudent = studentRepository.save(student);

        org.springframework.security.core.userdetails.UserDetails userDetails = 
            org.springframework.security.core.userdetails.User.builder()
                .username(savedStudent.getEmail())
                .password(savedStudent.getPassword())
                .authorities("ROLE_STUDENT")
                .build();
        
        String token = jwtUtil.generateToken(userDetails, "STUDENT");
        
        return AuthResponse.builder()
                .token(token)
                .email(savedStudent.getEmail())
                .name(savedStudent.getName())
                .role("STUDENT")
                .userId(savedStudent.getUserId())
                .build();
    }
    

    public StudentResponse getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        return mapToResponse(student);
    }
    

    public Page<StudentResponse> getAllStudents(Pageable pageable) {
        return studentRepository.findAll(pageable).map(this::mapToResponse);
    }


    public Page<StudentResponse> getStudentsByOpenToWork(Boolean openToWork, Pageable pageable) {
        return studentRepository.findByOpenToWork(openToWork, pageable).map(this::mapToResponse);
    }
    
    @Transactional
    public StudentResponse updateStudent(Long id, StudentUpdateRequest request) {

        authHelper.verifyStudentOwnership(id);
        
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        
        if (request.getPassword() != null) {
            student.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        if (request.getName() != null) {
            student.setName(request.getName());
        }
        if (request.getAbout() != null) {
            student.setAbout(request.getAbout());
        }
        if (request.getProfilePictureUrl() != null) {
            student.setProfilePictureUrl(request.getProfilePictureUrl());
        }
        if (request.getCity() != null) {
            student.setCity(request.getCity());
        }
        if (request.getGovernorate() != null) {
            student.setGovernorate(request.getGovernorate());
        }
        if (request.getOpenToWork() != null) {
            student.setOpenToWork(request.getOpenToWork());
        }
        if (request.getCvFile() != null) {
            student.setCvFile(request.getCvFile());
        }
        
        Student updatedStudent = studentRepository.save(student);
        return mapToResponse(updatedStudent);
    }
    

    @Transactional
    public void deleteStudent(Long id) {

        authHelper.verifyStudentOwnership(id);
        
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student", "id", id);
        }
        studentRepository.deleteById(id);
    }
    
    private StudentResponse mapToResponse(Student student) {
        StudentResponse response = new StudentResponse();
        response.setUserId(student.getUserId());
        response.setEmail(student.getEmail());
        response.setName(student.getName());
        response.setAbout(student.getAbout());
        response.setUserType(student.getUserType());
        response.setProfilePictureUrl(student.getProfilePictureUrl());
        response.setCity(student.getCity());
        response.setGovernorate(student.getGovernorate());
        response.setOpenToWork(student.getOpenToWork());
        response.setCvFile(student.getCvFile());
        return response;
    }
}
