package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.Internship;
import com.inturn.inturn_app.enums.WorkArrangement;
import com.inturn.inturn_app.enums.WorkTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InternshipRepository extends JpaRepository<Internship, Long> {
    Page<Internship> findByCompany_UserId(Long companyId, Pageable pageable);
    Page<Internship> findByWorkArrangement(WorkArrangement workArrangement, Pageable pageable);
    Page<Internship> findByWorkTime(WorkTime workTime, Pageable pageable);
    Page<Internship> findByIsPaid(Boolean isPaid, Pageable pageable);
    Page<Internship> findByCityAndGovernorate(String city, String governorate, Pageable pageable);
}
