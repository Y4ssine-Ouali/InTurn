package com.inturn.inturn_app.repositories;

import com.inturn.inturn_app.entities.Skill;
import com.inturn.inturn_app.entities.embeddable.SkillId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SkillRepository extends JpaRepository<Skill, SkillId> {
    List<Skill> findByStudent_UserId(Long studentId);
    void deleteByStudent_UserId(Long studentId);
}
