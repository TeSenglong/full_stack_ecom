package com.example.backend.exception;

// Exception class: represents a bad request error
public class BadRequestException extends RuntimeException {

	// Constructor: creates bad request exception and initializes its data
	public BadRequestException(String message) {
		super(message);
	}
}
