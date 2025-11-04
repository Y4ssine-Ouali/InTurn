package com.inturn.inturn_app.entities;

import com.inturn.inturn_app.enums.WorkArrangement;
import com.inturn.inturn_app.enums.WorkTime;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Internship")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Internship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="internship_id")
    private Long internshipId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @Column(name="title", nullable = false, length=255)
    private String title;

    @Column(name="description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name="work_arrangement", nullable = false)
    private WorkArrangement workArrangement;

    @Enumerated(EnumType.STRING)
    @Column(name="work_time", nullable = false)
    private WorkTime workTime;

    @Column(name="start_date", nullable = false)
    private LocalDate startDate;

    @Column(name="end_date", nullable = false)
    private LocalDate endDate;

    @Column(name="is_paid", nullable = false)
    private Boolean isPaid;

    @Column(name="min_expected_salary", precision = 10, scale = 2)
    private BigDecimal minExpectedSalary;

    @Column(name="max_expected_salary", precision = 10, scale = 2)
    private BigDecimal maxExpectedSalary;

    @Column(name="city", nullable = false, length = 255)
    private String city;

    @Column(name="governorate", nullable = false, length = 255)
    private String governorate;
    
    @OneToMany(mappedBy = "internship", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InternshipResponsibility> responsibilities = new ArrayList<>();
    
    @OneToMany(mappedBy = "internship", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Application> applications = new ArrayList<>();
}
