package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.InternshipResponsibility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternshipResponsibilityRepository extends JpaRepository<InternshipResponsibility, Long> {
    List<InternshipResponsibility> findByInternship_InternshipId(Long internshipId);
}
