package com.example.learningportal.exception;

// Thrown for business rule violations (e.g. duplicate registration, email already exists).
// @ControllerAdvice catches this and returns a clean 400 JSON response.
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
