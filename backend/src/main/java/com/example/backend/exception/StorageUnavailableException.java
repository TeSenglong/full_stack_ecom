package com.example.backend.exception;

// Exception class: represents a storage unavailable error
public class StorageUnavailableException extends RuntimeException {

    // Constructor: creates storage unavailable exception and initializes its data
    public StorageUnavailableException(String message) {
        super(message);
    }
}
