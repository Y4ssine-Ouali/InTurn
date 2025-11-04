package com.inturn.inturn_app.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SavedInternshipResponse {
    private Long studentId;
    private Long internshipId;
    private InternshipResponse internship;
}
