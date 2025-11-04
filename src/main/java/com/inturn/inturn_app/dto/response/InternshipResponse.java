package com.inturn.inturn_app.dto.response;

import com.inturn.inturn_app.enums.WorkArrangement;
import com.inturn.inturn_app.enums.WorkTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InternshipResponse {
    private Long internshipId;
    private Long companyId;
    private String companyName;
    private String title;
    private String description;
    private WorkArrangement workArrangement;
    private WorkTime workTime;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isPaid;
    private BigDecimal minExpectedSalary;
    private BigDecimal maxExpectedSalary;
    private String city;
    private String governorate;
    private List<String> responsibilities;
}
