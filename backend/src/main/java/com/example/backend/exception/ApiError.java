package com.example.backend.exception;

import java.time.Instant;
import java.util.Map;

// Record: groups the api error data
public record ApiError(
		Instant timestamp,
		int status,
		String error,
		String message,
		String path,
		Map<String, String> validationErrors
) {
}
