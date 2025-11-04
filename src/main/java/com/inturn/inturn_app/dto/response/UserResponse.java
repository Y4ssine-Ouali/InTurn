package com.inturn.inturn_app.dto.response;

import com.inturn.inturn_app.enums.UserType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long userId;
    private String email;
    private String name;
    private String about;
    private UserType userType;
    private String profilePictureUrl;
    private String city;
    private String governorate;
}
