package com.inturn.inturn_app.dto.response;

import com.inturn.inturn_app.enums.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationResponse {
    private Long studentId;
    private String studentName;
    private Long internshipId;
    private String internshipTitle;
    private LocalDate applicationDate;
    private ApplicationStatus applicationStatus;
}
