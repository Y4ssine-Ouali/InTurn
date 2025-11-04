package com.inturn.inturn_app.entities;

import com.inturn.inturn_app.entities.embeddable.ExperienceId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Experience")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Experience {

    @EmbeddedId
    private ExperienceId id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("studentId")
    @JoinColumn(name = "student_id")
    private Student student;

    @Column(name="description", columnDefinition = "TEXT")
    private String description;
}
