package com.inturn.inturn_app.entities;

import com.inturn.inturn_app.entities.embeddable.SavedInternshipId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "SavedInternship")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SavedInternship {

    @EmbeddedId
    private SavedInternshipId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("studentId")
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("internshipId")
    @JoinColumn(name = "internship_id")
    private Internship internship;

    @Column(name = "saved_at", nullable = false)
    private LocalDateTime savedAt = LocalDateTime.now();
}