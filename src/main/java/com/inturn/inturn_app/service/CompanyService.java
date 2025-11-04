package com.inturn.inturn_app.service;

import com.inturn.inturn_app.dto.request.CompanyCreateRequest;
import com.inturn.inturn_app.dto.request.CompanyUpdateRequest;
import com.inturn.inturn_app.dto.response.AuthResponse;
import com.inturn.inturn_app.dto.response.CompanyResponse;
import com.inturn.inturn_app.security.AuthenticationHelper;
import com.inturn.inturn_app.security.JwtUtil;
import com.inturn.inturn_app.entities.Company;
import com.inturn.inturn_app.entities.Industry;
import com.inturn.inturn_app.enums.UserType;
import com.inturn.inturn_app.exception.DuplicateResourceException;
import com.inturn.inturn_app.exception.ResourceNotFoundException;
import com.inturn.inturn_app.repositories.CompanyRepository;
import com.inturn.inturn_app.repositories.IndustryRepository;
import com.inturn.inturn_app.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor

public class CompanyService {
    
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final IndustryRepository industryRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationHelper authHelper;
    
    @Transactional
    public AuthResponse createCompany(CompanyCreateRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("User", "email", request.getEmail());
        }
        
        Company company = new Company();
        company.setPassword(passwordEncoder.encode(request.getPassword()));
        company.setEmail(request.getEmail());
        company.setName(request.getName());
        company.setAbout(request.getAbout());
        company.setUserType(UserType.COMPANY);
        company.setProfilePictureUrl(request.getProfilePictureUrl());
        company.setCity(request.getCity());
        company.setGovernorate(request.getGovernorate());
        company.setWebsiteUrl(request.getWebsiteUrl());
        company.setStartWorkDay(request.getStartWorkDay());
        company.setEndWorkDay(request.getEndWorkDay());
        
        if (request.getIndustryId() != null) {
            Industry industry = industryRepository.findById(request.getIndustryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Industry", "id", request.getIndustryId()));
            company.setIndustry(industry);
        }
        
        Company savedCompany = companyRepository.save(company);

        org.springframework.security.core.userdetails.UserDetails userDetails = 
            org.springframework.security.core.userdetails.User.builder()
                .username(savedCompany.getEmail())
                .password(savedCompany.getPassword())
                .authorities("ROLE_COMPANY")
                .build();
        
        String token = jwtUtil.generateToken(userDetails, "COMPANY");
        
        return AuthResponse.builder()
                .token(token)
                .email(savedCompany.getEmail())
                .name(savedCompany.getName())
                .role("COMPANY")
                .userId(savedCompany.getUserId())
                .build();
    }
    


    public CompanyResponse getCompanyById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company", "id", id));
        return mapToResponse(company);
    }
    

    public Page<CompanyResponse> getAllCompanies(Pageable pageable) {
        return companyRepository.findAll(pageable).map(this::mapToResponse);
    }
    

    public Page<CompanyResponse> getCompaniesByIndustry(Integer industryId, Pageable pageable) {
        return companyRepository.findByIndustry_IndustryId(industryId, pageable).map(this::mapToResponse);
    }
    
    @Transactional
    public CompanyResponse updateCompany(Long id, CompanyUpdateRequest request) {
        // Verify the company can only update their own profile
        authHelper.verifyCompanyOwnership(id);
        
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company", "id", id));
        
        if (request.getPassword() != null) {
            company.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        if (request.getName() != null) {
            company.setName(request.getName());
        }
        if (request.getAbout() != null) {
            company.setAbout(request.getAbout());
        }
        if (request.getProfilePictureUrl() != null) {
            company.setProfilePictureUrl(request.getProfilePictureUrl());
        }
        if (request.getCity() != null) {
            company.setCity(request.getCity());
        }
        if (request.getGovernorate() != null) {
            company.setGovernorate(request.getGovernorate());
        }
        if (request.getWebsiteUrl() != null) {
            company.setWebsiteUrl(request.getWebsiteUrl());
        }
        if (request.getIndustryId() != null) {
            Industry industry = industryRepository.findById(request.getIndustryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Industry", "id", request.getIndustryId()));
            company.setIndustry(industry);
        }
        if (request.getStartWorkDay() != null) {
            company.setStartWorkDay(request.getStartWorkDay());
        }
        if (request.getEndWorkDay() != null) {
            company.setEndWorkDay(request.getEndWorkDay());
        }
        
        Company updatedCompany = companyRepository.save(company);
        return mapToResponse(updatedCompany);
    }
    
    @Transactional
    public void deleteCompany(Long id) {
        authHelper.verifyCompanyOwnership(id);
        
        if (!companyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Company", "id", id);
        }
        companyRepository.deleteById(id);
    }
    
    private CompanyResponse mapToResponse(Company company) {
        CompanyResponse response = new CompanyResponse();
        response.setUserId(company.getUserId());
        response.setEmail(company.getEmail());
        response.setName(company.getName());
        response.setAbout(company.getAbout());
        response.setUserType(company.getUserType());
        response.setProfilePictureUrl(company.getProfilePictureUrl());
        response.setCity(company.getCity());
        response.setGovernorate(company.getGovernorate());
        response.setWebsiteUrl(company.getWebsiteUrl());
        response.setStartWorkDay(company.getStartWorkDay());
        response.setEndWorkDay(company.getEndWorkDay());
        
        if (company.getIndustry() != null) {
            response.setIndustryId(company.getIndustry().getIndustryId());
            response.setIndustryName(company.getIndustry().getIndustry());
        }
        
        return response;
    }
}
