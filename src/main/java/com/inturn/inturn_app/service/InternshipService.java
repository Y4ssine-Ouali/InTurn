package com.inturn.inturn_app.service;

import com.inturn.inturn_app.dto.request.InternshipCreateRequest;
import com.inturn.inturn_app.dto.request.InternshipUpdateRequest;
import com.inturn.inturn_app.dto.response.InternshipResponse;
import com.inturn.inturn_app.entities.Company;
import com.inturn.inturn_app.entities.Internship;
import com.inturn.inturn_app.entities.InternshipResponsibility;
import com.inturn.inturn_app.enums.WorkArrangement;
import com.inturn.inturn_app.enums.WorkTime;
import com.inturn.inturn_app.exception.InvalidRequestException;
import com.inturn.inturn_app.exception.ResourceNotFoundException;
import com.inturn.inturn_app.repositories.CompanyRepository;
import com.inturn.inturn_app.repositories.InternshipRepository;
import com.inturn.inturn_app.security.AuthenticationHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InternshipService {
    
    private final InternshipRepository internshipRepository;
    private final CompanyRepository companyRepository;
    private final AuthenticationHelper authHelper;
    

    @Transactional
    public InternshipResponse createInternship(InternshipCreateRequest request) {

        authHelper.verifyCompanyOwnership(request.getCompanyId());
        
        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException("Company", "id", request.getCompanyId()));
        
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new InvalidRequestException("End date must be after start date");
        }
        
        if (request.getMinExpectedSalary() != null && request.getMaxExpectedSalary() != null &&
            request.getMaxExpectedSalary().compareTo(request.getMinExpectedSalary()) < 0) {
            throw new InvalidRequestException("Maximum salary must be greater than or equal to minimum salary");
        }
        
        Internship internship = new Internship();
        internship.setCompany(company);
        internship.setTitle(request.getTitle());
        internship.setDescription(request.getDescription());
        internship.setWorkArrangement(request.getWorkArrangement());
        internship.setWorkTime(request.getWorkTime());
        internship.setStartDate(request.getStartDate());
        internship.setEndDate(request.getEndDate());
        internship.setIsPaid(request.getIsPaid());
        internship.setMinExpectedSalary(request.getMinExpectedSalary());
        internship.setMaxExpectedSalary(request.getMaxExpectedSalary());
        internship.setCity(request.getCity());
        internship.setGovernorate(request.getGovernorate());
        internship.setResponsibilities(new ArrayList<>());
        
        if (request.getResponsibilities() != null) {
            for (String resp : request.getResponsibilities()) {
                InternshipResponsibility responsibility = new InternshipResponsibility();
                responsibility.setInternship(internship);
                responsibility.setResponsibility(resp);
                internship.getResponsibilities().add(responsibility);
            }
        }
        
        Internship savedInternship = internshipRepository.save(internship);
        return mapToResponse(savedInternship);
    }
    

    public InternshipResponse getInternshipById(Long id) {
        Internship internship = internshipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Internship", "id", id));
        return mapToResponse(internship);
    }
    

    public Page<InternshipResponse> getAllInternships(Pageable pageable) {
        return internshipRepository.findAll(pageable).map(this::mapToResponse);
    }


    public Page<InternshipResponse> getInternshipsByCompany(Long companyId, Pageable pageable) {

        if(!companyRepository.existsById(companyId)) {
            throw new ResourceNotFoundException("Company", "id", companyId);
        }

        return internshipRepository.findByCompany_UserId(companyId, pageable).map(this::mapToResponse);
    }

    public Page<InternshipResponse> getInternshipsByWorkArrangement(WorkArrangement workArrangement, Pageable pageable) {
        return internshipRepository.findByWorkArrangement(workArrangement, pageable).map(this::mapToResponse);
    }

    public Page<InternshipResponse> getInternshipsByWorkTime(WorkTime workTime, Pageable pageable) {
        return internshipRepository.findByWorkTime(workTime, pageable).map(this::mapToResponse);
    }

    public Page<InternshipResponse> getInternshipsByLocation(String city, String governorate, Pageable pageable) {
        return internshipRepository.findByCityAndGovernorate(city, governorate, pageable).map(this::mapToResponse);
    }
    
    @Transactional
    public InternshipResponse updateInternship(Long id, InternshipUpdateRequest request) {
        Internship internship = internshipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Internship", "id", id));
        

        authHelper.verifyCompanyOwnership(internship.getCompany().getUserId());
        
        if (request.getTitle() != null) {
            internship.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            internship.setDescription(request.getDescription());
        }
        if (request.getWorkArrangement() != null) {
            internship.setWorkArrangement(request.getWorkArrangement());
        }
        if (request.getWorkTime() != null) {
            internship.setWorkTime(request.getWorkTime());
        }
        if (request.getStartDate() != null) {
            internship.setStartDate(request.getStartDate());
        }
        if (request.getEndDate() != null) {
            internship.setEndDate(request.getEndDate());
        }
        if (internship.getEndDate().isBefore(internship.getStartDate())) {
            throw new InvalidRequestException("End date must be after start date");
        }
        if (request.getIsPaid() != null) {
            internship.setIsPaid(request.getIsPaid());
        }
        if (request.getMinExpectedSalary() != null) {
            internship.setMinExpectedSalary(request.getMinExpectedSalary());
        }
        if (request.getMaxExpectedSalary() != null) {
            internship.setMaxExpectedSalary(request.getMaxExpectedSalary());
        }
        if (internship.getMinExpectedSalary() != null && internship.getMaxExpectedSalary() != null &&
            internship.getMaxExpectedSalary().compareTo(internship.getMinExpectedSalary()) < 0) {
            throw new InvalidRequestException("Maximum salary must be greater than or equal to minimum salary");
        }
        if (request.getCity() != null) {
            internship.setCity(request.getCity());
        }
        if (request.getGovernorate() != null) {
            internship.setGovernorate(request.getGovernorate());
        }
        if (request.getResponsibilities() != null) {
            internship.getResponsibilities().clear();
            for (String resp : request.getResponsibilities()) {
                InternshipResponsibility responsibility = new InternshipResponsibility();
                responsibility.setInternship(internship);
                responsibility.setResponsibility(resp);
                internship.getResponsibilities().add(responsibility);
            }
        }
        
        Internship updatedInternship = internshipRepository.save(internship);
        return mapToResponse(updatedInternship);
    }
    

    @Transactional
    public void deleteInternship(Long id) {
        Internship internship = internshipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Internship", "id", id));

        authHelper.verifyCompanyOwnership(internship.getCompany().getUserId());
        internshipRepository.deleteById(id);
    }
    
    private InternshipResponse mapToResponse(Internship internship) {
        InternshipResponse response = new InternshipResponse();
        response.setInternshipId(internship.getInternshipId());
        response.setCompanyId(internship.getCompany().getUserId());
        response.setCompanyName(internship.getCompany().getName());
        response.setTitle(internship.getTitle());
        response.setDescription(internship.getDescription());
        response.setWorkArrangement(internship.getWorkArrangement());
        response.setWorkTime(internship.getWorkTime());
        response.setStartDate(internship.getStartDate());
        response.setEndDate(internship.getEndDate());
        response.setIsPaid(internship.getIsPaid());
        response.setMinExpectedSalary(internship.getMinExpectedSalary());
        response.setMaxExpectedSalary(internship.getMaxExpectedSalary());
        response.setCity(internship.getCity());
        response.setGovernorate(internship.getGovernorate());
        response.setResponsibilities(
            internship.getResponsibilities().stream()
                .map(InternshipResponsibility::getResponsibility)
                .collect(Collectors.toList())
        );
        return response;
    }
}
