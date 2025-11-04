package com.inturn.inturn_app.service;

import com.inturn.inturn_app.dto.request.IndustryRequest;
import com.inturn.inturn_app.dto.response.IndustryResponse;
import com.inturn.inturn_app.entities.Industry;
import com.inturn.inturn_app.exception.DuplicateResourceException;
import com.inturn.inturn_app.exception.ResourceNotFoundException;
import com.inturn.inturn_app.repositories.IndustryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class IndustryService {
    
    private final IndustryRepository industryRepository;
    

    public IndustryResponse createIndustry(IndustryRequest request) {
        if (industryRepository.existsByIndustry(request.getIndustry())) {
            throw new DuplicateResourceException("Industry", "name", request.getIndustry());
        }
        
        Industry industry = new Industry();
        industry.setIndustry(request.getIndustry());
        
        Industry savedIndustry = industryRepository.save(industry);
        return mapToResponse(savedIndustry);
    }
    

    @Transactional(readOnly = true)
    public IndustryResponse getIndustryById(Integer id) {
        Industry industry = industryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Industry", "id", id));
        return mapToResponse(industry);
    }
    

    @Transactional(readOnly = true)
    public List<IndustryResponse> getAllIndustries() {
        return industryRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    

    @Transactional(readOnly = true)
    public Page<IndustryResponse> getAllIndustries(Pageable pageable) {
        return industryRepository.findAll(pageable).map(this::mapToResponse);
    }
    

    public IndustryResponse updateIndustry(Integer id, IndustryRequest request) {
        Industry industry = industryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Industry", "id", id));
        
        if (!industry.getIndustry().equals(request.getIndustry()) && 
            industryRepository.existsByIndustry(request.getIndustry())) {
            throw new DuplicateResourceException("Industry", "name", request.getIndustry());
        }
        
        industry.setIndustry(request.getIndustry());
        Industry updatedIndustry = industryRepository.save(industry);
        return mapToResponse(updatedIndustry);
    }
    

    public void deleteIndustry(Integer id) {
        if (!industryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Industry", "id", id);
        }
        industryRepository.deleteById(id);
    }
    
    private IndustryResponse mapToResponse(Industry industry) {
        IndustryResponse response = new IndustryResponse();
        response.setIndustryId(industry.getIndustryId());
        response.setIndustry(industry.getIndustry());
        return response;
    }
}
