package com.thewinnersolutions.mebroker.user_service.exception;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String message) {
        super(message);
    }

    public UserAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }

    public UserAlreadyExistsException(Long userId) {
        super("User not found with ID: " + userId);
    }

    public UserAlreadyExistsException(String field, String value) {
        super("User Already Exists with " + field + ": " + value);
    }
}
