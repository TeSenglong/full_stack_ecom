package com.example.backend.exception;

// Exception class: represents a resource not found error
public class ResourceNotFoundException extends RuntimeException {

	// Constructor: creates resource not found exception and initializes its data
	public ResourceNotFoundException(String message) {
		super(message);
	}
}
