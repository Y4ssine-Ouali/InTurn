package com.inturn.inturn_app.entities.embeddable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExperienceId implements Serializable {
    
    @Column(name = "student_id")
    private Long studentId;
    
    @Column(name = "company", length = 100)
    private String company;
    
    @Column(name = "title", length = 100)
    private String title;
    
    @Column(name = "start_date")
    private LocalDate startDate;
    
    @Column(name = "end_date")
    private LocalDate endDate;
}
