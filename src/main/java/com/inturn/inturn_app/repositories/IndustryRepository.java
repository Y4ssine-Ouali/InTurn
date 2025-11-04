package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.Industry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IndustryRepository extends JpaRepository<Industry, Integer> {
    Optional<Industry> findByIndustry(String industry);
    boolean existsByIndustry(String industry);
}
