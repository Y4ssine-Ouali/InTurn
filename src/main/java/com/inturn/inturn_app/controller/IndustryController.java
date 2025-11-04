package com.inturn.inturn_app.controller;

import com.inturn.inturn_app.dto.request.IndustryRequest;
import com.inturn.inturn_app.dto.response.IndustryResponse;
import com.inturn.inturn_app.service.IndustryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/industries")
@RequiredArgsConstructor
public class IndustryController {
    
    private final IndustryService industryService;
    
    @PostMapping
    public ResponseEntity<IndustryResponse> createIndustry(@Valid @RequestBody IndustryRequest request) {
        IndustryResponse response = industryService.createIndustry(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<IndustryResponse> getIndustryById(@PathVariable Integer id) {
        IndustryResponse response = industryService.getIndustryById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<IndustryResponse>> getAllIndustries() {
        List<IndustryResponse> response = industryService.getAllIndustries();
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/paginated")
    public ResponseEntity<Page<IndustryResponse>> getAllIndustriesPaginated(Pageable pageable) {
        Page<IndustryResponse> response = industryService.getAllIndustries(pageable);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<IndustryResponse> updateIndustry(
            @PathVariable Integer id, @Valid @RequestBody IndustryRequest request) {
        IndustryResponse response = industryService.updateIndustry(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIndustry(@PathVariable Integer id) {
        industryService.deleteIndustry(id);
        return ResponseEntity.noContent().build();
    }
}
