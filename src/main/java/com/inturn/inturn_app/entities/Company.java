package com.inturn.inturn_app.entities;

import com.inturn.inturn_app.enums.WorkDay;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Company")
@PrimaryKeyJoinColumn(name = "company_id")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Company extends User {

    @Column(name="website_url", length=255)
    private String websiteUrl;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "industry_id")
    private Industry industry;

    @Enumerated(EnumType.STRING)
    @Column(name = "start_work_day")
    private WorkDay startWorkDay;

    @Enumerated(EnumType.STRING)
    @Column(name = "end_work_day")
    private WorkDay endWorkDay;
    
    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CompanyBenefit> benefits = new ArrayList<>();
    
    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Internship> internships = new ArrayList<>();
}
