package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.Application;
import com.inturn.inturn_app.entities.embeddable.ApplicationId;
import com.inturn.inturn_app.enums.ApplicationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, ApplicationId> {
    Page<Application> findByStudent_UserId(Long studentId, Pageable pageable);
    Page<Application> findByInternship_InternshipId(Long internshipId, Pageable pageable);
    Page<Application> findByApplicationStatus(ApplicationStatus status, Pageable pageable);
}
