package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.CompanyBenefit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyBenefitRepository extends JpaRepository<CompanyBenefit, Long> {
    List<CompanyBenefit> findByCompany_UserId(Long companyId);
}
