package com.inturn.inturn_app.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class SavedInternshipRequest {

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Internship ID is required")
    private Long internshipId;

}
