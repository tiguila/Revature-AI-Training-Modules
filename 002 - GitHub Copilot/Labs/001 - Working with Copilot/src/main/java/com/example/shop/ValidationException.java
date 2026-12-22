package com.example.shop;

// Thrown for any invalid input in this project.
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }
}
