package com.example.backend.dto.account;

import jakarta.validation.constraints.NotBlank;

// Record: groups the deactivate account request data
public record DeactivateAccountRequest(
        @NotBlank(message = "password is required") String password
) {
}
