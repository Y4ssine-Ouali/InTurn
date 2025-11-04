package com.inturn.inturn_app.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExperienceResponse {
    private Long studentId;
    private String company;
    private String title;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
}
