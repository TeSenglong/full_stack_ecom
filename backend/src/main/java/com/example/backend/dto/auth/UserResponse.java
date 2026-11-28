package com.example.backend.dto.auth;

import com.example.backend.model.AppUser;
import com.example.backend.model.UserRole;

// Record: groups the user response data
public record UserResponse(
        Long id,
        String email,
        String displayName,
        UserRole role,
        String avatarUrl
) {
    // Method: converts source data into this response
    public static UserResponse from(AppUser user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getDisplayName(),
                user.getRole(),
                user.getAvatarUrl()
        );
    }
}
