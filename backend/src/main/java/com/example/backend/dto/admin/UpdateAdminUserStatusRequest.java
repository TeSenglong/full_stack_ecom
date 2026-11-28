package com.example.backend.dto.admin;

import jakarta.validation.constraints.NotNull;

// Record: groups the update admin user status request data
public record UpdateAdminUserStatusRequest(
        @NotNull(message = "enabled is required") Boolean enabled
) {
}
