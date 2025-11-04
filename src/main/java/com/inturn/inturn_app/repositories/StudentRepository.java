package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Page<Student> findByOpenToWork(Boolean openToWork, Pageable pageable);
}
