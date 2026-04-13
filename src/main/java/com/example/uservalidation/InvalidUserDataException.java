package com.example.uservalidation;

/**
 * Custom exception used to indicate that user data is invalid.
 * This exception is thrown when validation rules for a User object fail.
 */
public class InvalidUserDataException extends Exception {

    /**
     * Constructor that accepts a custom error message.
     *
     * @param message detailed explanation of what validation failed
     */
    public InvalidUserDataException(String message) {
        super(message); // Passes the message to the parent Exception class
    }
}