package com.inturn.inturn_app.dto.request;

import com.inturn.inturn_app.enums.ApplicationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationUpdateRequest {
    
    @NotNull(message = "Application status is required")
    private ApplicationStatus applicationStatus;
}
