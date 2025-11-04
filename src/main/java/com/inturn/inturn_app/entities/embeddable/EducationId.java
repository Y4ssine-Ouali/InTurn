package com.inturn.inturn_app.entities.embeddable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EducationId implements Serializable {
    
    @Column(name = "student_id")
    private Long studentId;
    
    @Column(name = "institution", length = 255)
    private String institution;
    
    @Column(name = "diploma", length = 255)
    private String diploma;
    
    @Column(name = "specialization", length = 255)
    private String specialization;
}
