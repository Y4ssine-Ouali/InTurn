package com.inturn.inturn_app.security;

import com.inturn.inturn_app.entities.User;
import com.inturn.inturn_app.enums.UserType;
import com.inturn.inturn_app.exception.ResourceNotFoundException;
import com.inturn.inturn_app.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthenticationHelper {

    private final UserRepository userRepository;


    public String getCurrentUserEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new AccessDeniedException("User is not authenticated");
        }
        return authentication.getName();
    }


    public User getCurrentUser() {
        String email = getCurrentUserEmail();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }


    public Long getCurrentUserId() {
        return getCurrentUser().getUserId();
    }


    public boolean hasRole(UserType role) {
        User user = getCurrentUser();
        return user.getUserType() == role;
    }


    public void verifyStudentOwnership(Long requestedStudentId) {
        User currentUser = getCurrentUser();
        

        if (currentUser.getUserType() != UserType.STUDENT) {
            throw new AccessDeniedException("Only students can access this resource");
        }
        

        if (!currentUser.getUserId().equals(requestedStudentId)) {
            throw new AccessDeniedException("You can only access your own resources");
        }
    }


    public void verifyCompanyOwnership(Long requestedCompanyId) {
        User currentUser = getCurrentUser();
        

        if (currentUser.getUserType() != UserType.COMPANY) {
            throw new AccessDeniedException("Only companies can access this resource");
        }
        

        if (!currentUser.getUserId().equals(requestedCompanyId)) {
            throw new AccessDeniedException("You can only access your own resources");
        }
    }


    public boolean isStudentOwner(Long studentId) {
        try {
            User currentUser = getCurrentUser();
            return currentUser.getUserType() == UserType.STUDENT 
                   && currentUser.getUserId().equals(studentId);
        } catch (Exception e) {
            return false;
        }
    }


    public boolean isCompanyOwner(Long companyId) {
        try {
            User currentUser = getCurrentUser();
            return currentUser.getUserType() == UserType.COMPANY 
                   && currentUser.getUserId().equals(companyId);
        } catch (Exception e) {
            return false;
        }
    }
}
