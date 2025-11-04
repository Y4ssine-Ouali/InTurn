package com.inturn.inturn_app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IndustryRequest {
    
    @NotBlank(message = "Industry name is required")
    @Size(max = 255, message = "Industry name must not exceed 255 characters")
    private String industry;
}
