package com.quizsystem.exception;

// Thrown when we try to find something in the database but it doesn't exist
// For example: finding a question by ID that doesn't exist
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    // Convenience constructor to create messages like "Question not found with id: 5"
    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(resourceName + " not found with " + fieldName + ": " + fieldValue);
    }
}
