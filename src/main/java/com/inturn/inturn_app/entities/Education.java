package com.inturn.inturn_app.entities;

import com.inturn.inturn_app.entities.embeddable.EducationId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name="Education")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Education {

    @EmbeddedId
    private EducationId id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("studentId")
    @JoinColumn(name = "student_id")
    private Student student;

    @Column(name="start_date", nullable = false)
    private LocalDate startDate;

    @Column(name="end_date")
    private LocalDate endDate;

    @Column(name="description", columnDefinition = "TEXT")
    private String description;
}
