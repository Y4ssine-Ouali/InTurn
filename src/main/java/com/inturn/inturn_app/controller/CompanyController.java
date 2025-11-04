package com.inturn.inturn_app.controller;

import com.inturn.inturn_app.dto.request.CompanyCreateRequest;
import com.inturn.inturn_app.dto.request.CompanyUpdateRequest;
import com.inturn.inturn_app.dto.response.AuthResponse;
import com.inturn.inturn_app.dto.response.CompanyResponse;
import com.inturn.inturn_app.service.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {
    
    private final CompanyService companyService;
    
    @PostMapping
    public ResponseEntity<AuthResponse> createCompany(@Valid @RequestBody CompanyCreateRequest request) {
        AuthResponse response = companyService.createCompany(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> getCompanyById(@PathVariable Long id) {
        CompanyResponse response = companyService.getCompanyById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<Page<CompanyResponse>> getAllCompanies(Pageable pageable) {
        Page<CompanyResponse> response = companyService.getAllCompanies(pageable);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/by-industry/{industryId}")
    public ResponseEntity<Page<CompanyResponse>> getCompaniesByIndustry(
            @PathVariable Integer industryId, Pageable pageable) {
        Page<CompanyResponse> response = companyService.getCompaniesByIndustry(industryId, pageable);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponse> updateCompany(
            @PathVariable Long id, @Valid @RequestBody CompanyUpdateRequest request) {
        CompanyResponse response = companyService.updateCompany(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
        return ResponseEntity.noContent().build();
    }
}
