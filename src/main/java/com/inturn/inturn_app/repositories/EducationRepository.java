package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.Education;
import com.inturn.inturn_app.entities.embeddable.EducationId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducationRepository extends JpaRepository<Education, EducationId> {
    List<Education> findByStudent_UserId(Long studentId);
}
