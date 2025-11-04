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
public class ApplicationId implements Serializable {
    
    @Column(name = "student_id")
    private Long studentId;
    
    @Column(name = "internship_id")
    private Long internshipId;
}
