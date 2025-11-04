package com.inturn.inturn_app.controller;

import com.inturn.inturn_app.dto.request.ApplicationCreateRequest;
import com.inturn.inturn_app.dto.request.ApplicationUpdateRequest;
import com.inturn.inturn_app.dto.response.ApplicationResponse;
import com.inturn.inturn_app.enums.ApplicationStatus;
import com.inturn.inturn_app.service.ApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor

public class ApplicationController {
    
    private final ApplicationService applicationService;
    
    @PostMapping
    public ResponseEntity<ApplicationResponse> createApplication(@Valid @RequestBody ApplicationCreateRequest request) {
        ApplicationResponse response = applicationService.createApplication(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("students/{studentId}/internships/{internshipId}")
    public ResponseEntity<ApplicationResponse> getApplicationById(
            @PathVariable Long studentId, @PathVariable Long internshipId) {
        ApplicationResponse response = applicationService.getApplicationById(studentId, internshipId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<ApplicationResponse>> getAllApplications(Pageable pageable) {
        Page<ApplicationResponse> response = applicationService.getAllApplications(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/students/{studentId}")
    public ResponseEntity<Page<ApplicationResponse>> getApplicationsByStudent(
            @PathVariable Long studentId, Pageable pageable) {
        Page<ApplicationResponse> response = applicationService.getApplicationsByStudent(studentId, pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/internships/{internshipId}")
    public ResponseEntity<Page<ApplicationResponse>> getApplicationsByInternship(
            @PathVariable Long internshipId, Pageable pageable) {
        Page<ApplicationResponse> response = applicationService.getApplicationsByInternship(internshipId, pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/by-status")
    public ResponseEntity<Page<ApplicationResponse>> getApplicationsByStatus(
            @RequestParam ApplicationStatus status, Pageable pageable) {
        Page<ApplicationResponse> response = applicationService.getApplicationsByStatus(status, pageable);
        return ResponseEntity.ok(response);
    }
    
    @PatchMapping("students/{studentId}/internships/{internshipId}")
    public ResponseEntity<ApplicationResponse> updateApplicationStatus(
            @PathVariable Long studentId, @PathVariable Long internshipId,
            @Valid @RequestBody ApplicationUpdateRequest request) {
        ApplicationResponse response = applicationService.updateApplicationStatus(studentId, internshipId, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("students/{studentId}/internships/{internshipId}")
    public ResponseEntity<Void> deleteApplication(
            @PathVariable Long studentId, @PathVariable Long internshipId) {
        applicationService.deleteApplication(studentId, internshipId);
        return ResponseEntity.noContent().build();
    }
}
