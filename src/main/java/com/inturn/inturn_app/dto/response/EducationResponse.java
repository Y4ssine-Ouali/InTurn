package com.inturn.inturn_app.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EducationResponse {
    private Long studentId;
    private String institution;
    private String diploma;
    private String specialization;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
}
