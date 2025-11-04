package com.inturn.inturn_app.entities;

import com.inturn.inturn_app.enums.UserType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name="User")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private Long userId;

    @Column(name="password", nullable = false, length=255)
    private String password;

    @Column(name="email", nullable = false, unique = true, length=100)
    private String email;

    @Column(name="name", nullable = false, length=50)
    private String name;

    @Column(name="about", columnDefinition = "TEXT")
    private String about;

    @Enumerated(EnumType.STRING)
    @Column(name="user_type", nullable = false)
    private UserType userType;

    @Column(name = "profile_picture_url", length = 512)
    private String profilePictureUrl;

    @Column(name="city", length = 255)
    private String city;

    @Column(length = 255)
    private String governorate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
