package com.inturn.inturn_app.controller;

import com.inturn.inturn_app.dto.request.InternshipCreateRequest;
import com.inturn.inturn_app.dto.request.InternshipUpdateRequest;
import com.inturn.inturn_app.dto.response.InternshipResponse;
import com.inturn.inturn_app.enums.WorkArrangement;
import com.inturn.inturn_app.enums.WorkTime;
import com.inturn.inturn_app.service.InternshipService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/internships")
@RequiredArgsConstructor
public class InternshipController {
    
    private final InternshipService internshipService;
    
    @PostMapping
    public ResponseEntity<InternshipResponse> createInternship(@Valid @RequestBody InternshipCreateRequest request) {
        InternshipResponse response = internshipService.createInternship(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<InternshipResponse> getInternshipById(@PathVariable Long id) {
        InternshipResponse response = internshipService.getInternshipById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<Page<InternshipResponse>> getAllInternships(Pageable pageable) {
        Page<InternshipResponse> response = internshipService.getAllInternships(pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/companies/{companyId}")
    public ResponseEntity<Page<InternshipResponse>> getInternshipsByCompany(
            @PathVariable Long companyId, Pageable pageable) {
        Page<InternshipResponse> response = internshipService.getInternshipsByCompany(companyId, pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/by-work-arrangement")
    public ResponseEntity<Page<InternshipResponse>> getInternshipsByWorkArrangement(
            @RequestParam WorkArrangement workArrangement, Pageable pageable) {
        Page<InternshipResponse> response = internshipService.getInternshipsByWorkArrangement(workArrangement, pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/by-work-time")

    public ResponseEntity<Page<InternshipResponse>> getInternshipsByWorkTime(
            @RequestParam WorkTime workTime, Pageable pageable) {
        Page<InternshipResponse> response = internshipService.getInternshipsByWorkTime(workTime, pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/by-location")
    public ResponseEntity<Page<InternshipResponse>> getInternshipsByLocation(
            @RequestParam String city, @RequestParam String governorate, Pageable pageable) {
        Page<InternshipResponse> response = internshipService.getInternshipsByLocation(city, governorate, pageable);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<InternshipResponse> updateInternship(
            @PathVariable Long id, @Valid @RequestBody InternshipUpdateRequest request) {
        InternshipResponse response = internshipService.updateInternship(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInternship(@PathVariable Long id) {
        internshipService.deleteInternship(id);
        return ResponseEntity.noContent().build();
    }
}
