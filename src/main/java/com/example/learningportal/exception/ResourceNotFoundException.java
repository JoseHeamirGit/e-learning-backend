package com.example.learningportal.exception;

// Thrown when a requested resource (course, user, section, content) does not exist.
// @ControllerAdvice catches this and returns a clean 404 JSON response.
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
