package com.inturn.inturn_app.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentUpdateRequest {
    
    @Size(min = 6, max = 255, message = "Password must be between 6 and 255 characters")
    private String password;

    @Size(max = 50, message = "Name must not exceed 50 characters")
    private String name;
    
    private String about;
    
    @Size(max = 512, message = "Profile picture URL must not exceed 512 characters")
    private String profilePictureUrl;
    
    @Size(max = 255, message = "City must not exceed 255 characters")
    private String city;
    
    @Size(max = 255, message = "Governorate must not exceed 255 characters")
    private String governorate;
    
    private Boolean openToWork;
    
    @Size(max = 512, message = "CV file URL must not exceed 512 characters")
    private String cvFile;
}
