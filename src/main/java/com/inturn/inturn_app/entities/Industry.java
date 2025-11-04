package com.inturn.inturn_app.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Industry")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Industry {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="industry_id")
    private Integer industryId;

    @Column(name="industry", length = 255, nullable = false, unique = true)
    private String industry;
    
    @OneToMany(mappedBy = "industry", cascade = CascadeType.ALL)
    private List<Company> companies = new ArrayList<>();
}
