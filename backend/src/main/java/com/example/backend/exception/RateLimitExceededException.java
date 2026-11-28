package com.example.backend.exception;

// Exception class: represents a rate limit exceeded error
public class RateLimitExceededException extends RuntimeException {

    private final long retryAfterSeconds;

    // Constructor: creates rate limit exceeded exception and initializes its data
    public RateLimitExceededException(String message, long retryAfterSeconds) {
        super(message);
        this.retryAfterSeconds = retryAfterSeconds;
    }

    // Getter method: returns the retry after seconds
    public long getRetryAfterSeconds() {
        return retryAfterSeconds;
    }
}
