package com.inturn.inturn_app.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "InternshipResponsibilities")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InternshipResponsibility {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "responsibility_id")
    private Long responsibilityId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "internship_id", nullable = false)
    private Internship internship;
    
    @Column(name = "responsibility", nullable = false, length = 255)
    private String responsibility;
}
