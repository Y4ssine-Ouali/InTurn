package com.inturn.inturn_app.controller;

import com.inturn.inturn_app.dto.request.SavedInternshipRequest;
import com.inturn.inturn_app.dto.response.SavedInternshipResponse;
import com.inturn.inturn_app.service.SavedInternshipService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/saved-internships")
@RequiredArgsConstructor
public class SavedInternshipController {
    
    private final SavedInternshipService savedInternshipService;
    
    @PostMapping
    public ResponseEntity<SavedInternshipResponse> saveInternship(@RequestBody SavedInternshipRequest savedInternshipRequest) {
        SavedInternshipResponse response = savedInternshipService.saveInternship(savedInternshipRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/students/{studentId}")
    public ResponseEntity<Page<SavedInternshipResponse>> getSavedInternships(
            @PathVariable Long studentId,
            Pageable pageable) {
        Page<SavedInternshipResponse> response = savedInternshipService.getSavedInternships(studentId, pageable);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/students/{studentId}/internships/{internshipId}")
    public ResponseEntity<Void> removeSavedInternship(
            @PathVariable Long studentId,
            @PathVariable Long internshipId) {
        savedInternshipService.removeSavedInternship(studentId, internshipId);
        return ResponseEntity.noContent().build();
    }
}
