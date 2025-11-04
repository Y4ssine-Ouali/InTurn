package com.inturn.inturn_app.dto.request;

import com.inturn.inturn_app.enums.WorkArrangement;
import com.inturn.inturn_app.enums.WorkTime;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InternshipUpdateRequest {
    
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;
    
    private String description;
    
    private WorkArrangement workArrangement;
    
    private WorkTime workTime;
    
    @Future(message = "Start date must be in the future")
    private LocalDate startDate;
    
    @Future(message = "End date must be in the future")
    private LocalDate endDate;
    
    private Boolean isPaid;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Minimum salary must be positive")
    private BigDecimal minExpectedSalary;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Maximum salary must be positive")
    private BigDecimal maxExpectedSalary;
    
    @Size(max = 255, message = "City must not exceed 255 characters")
    private String city;
    
    @Size(max = 255, message = "Governorate must not exceed 255 characters")
    private String governorate;
    
    private List<String> responsibilities;
}
