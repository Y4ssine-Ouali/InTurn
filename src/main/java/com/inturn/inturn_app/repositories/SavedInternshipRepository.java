package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.SavedInternship;
import com.inturn.inturn_app.entities.embeddable.SavedInternshipId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SavedInternshipRepository extends JpaRepository<SavedInternship, SavedInternshipId> {
    Page<SavedInternship> findByStudent_UserId(Long studentId, Pageable pageable);
    Optional<SavedInternship> findByStudent_UserIdAndInternship_InternshipId(Long studentId, Long internshipId);
    boolean existsByStudent_UserIdAndInternship_InternshipId(Long studentId, Long internshipId);
}
