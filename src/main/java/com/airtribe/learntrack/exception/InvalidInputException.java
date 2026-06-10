package com.airtribe.learntrack.exception;

/**
 * Custom exception thrown when the input provided by the user does not meet validation criteria.
 */
public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) {
        super(message);
    }
}
