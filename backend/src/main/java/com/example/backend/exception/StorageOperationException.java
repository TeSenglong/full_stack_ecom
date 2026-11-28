package com.example.backend.exception;

// Exception class: represents a storage operation error
public class StorageOperationException extends RuntimeException {

    // Constructor: creates storage operation exception and initializes its data
    public StorageOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
