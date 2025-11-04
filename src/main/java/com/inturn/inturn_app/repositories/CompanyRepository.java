package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.Company;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    Page<Company> findByIndustry_IndustryId(Integer industryId, Pageable pageable);
}
