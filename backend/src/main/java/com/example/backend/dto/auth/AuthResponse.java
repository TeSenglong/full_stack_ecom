package com.example.backend.dto.auth;

// Record: groups the auth response data
public record AuthResponse(
        String accessToken,
        String tokenType,
        long expiresIn,
        UserResponse user
) {
}