package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.Experience;
import com.inturn.inturn_app.entities.embeddable.ExperienceId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, ExperienceId> {
    List<Experience> findByStudent_UserId(Long studentId);
}
