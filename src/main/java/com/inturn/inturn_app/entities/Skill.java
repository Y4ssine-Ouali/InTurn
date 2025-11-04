package com.inturn.inturn_app.entities;

import com.inturn.inturn_app.entities.embeddable.SkillId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Skills")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Skill {
    
    @EmbeddedId
    private SkillId id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("studentId")
    @JoinColumn(name = "student_id")
    private Student student;
}
