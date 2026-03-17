package com.quizsystem.exception;

// Thrown when the user sends invalid or conflicting data
// For example: trying to register with an email that already exists
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
