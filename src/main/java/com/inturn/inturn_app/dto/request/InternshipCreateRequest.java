package com.inturn.inturn_app.dto.request;

import com.inturn.inturn_app.enums.WorkArrangement;
import com.inturn.inturn_app.enums.WorkTime;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InternshipCreateRequest {
    
    @NotNull(message = "Company ID is required")
    private Long companyId;
    
    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;
    
    @NotBlank(message = "Description is required")
    private String description;
    
    @NotNull(message = "Work arrangement is required")
    private WorkArrangement workArrangement;
    
    @NotNull(message = "Work time is required")
    private WorkTime workTime;
    
    @NotNull(message = "Start date is required")
    @Future(message = "Start date must be in the future")
    private LocalDate startDate;
    
    @NotNull(message = "End date is required")
    @Future(message = "End date must be in the future")
    private LocalDate endDate;
    
    @NotNull(message = "Paid status is required")
    private Boolean isPaid;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Minimum salary must be positive")
    private BigDecimal minExpectedSalary;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Maximum salary must be positive")
    private BigDecimal maxExpectedSalary;
    
    @NotBlank(message = "City is required")
    @Size(max = 255, message = "City must not exceed 255 characters")
    private String city;
    
    @NotBlank(message = "Governorate is required")
    @Size(max = 255, message = "Governorate must not exceed 255 characters")
    private String governorate;
    
    private List<String> responsibilities;
}
