package com.inturn.inturn_app.entities;

import com.inturn.inturn_app.entities.embeddable.ApplicationId;
import com.inturn.inturn_app.enums.ApplicationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "Application")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {
    
    @EmbeddedId
    private ApplicationId id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("studentId")
    @JoinColumn(name = "student_id")
    private Student student;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("internshipId")
    @JoinColumn(name = "internship_id")
    private Internship internship;
    
    @Column(name = "application_date", nullable = false)
    private LocalDate applicationDate;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "application_status", nullable = false)
    private ApplicationStatus applicationStatus;
}
