package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;
import java.util.regex.Pattern;

/**
 * Utility class to perform input validation checks.
 * Throws InvalidInputException if inputs are invalid.
 */
public class InputValidator {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    private InputValidator() {}

    /**
     * Validates that a string is not null or blank.
     */
    public static void validateRequiredString(String fieldName, String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty or null.");
        }
    }

    /**
     * Validates email format.
     */
    public static void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidInputException("Email cannot be empty or null.");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidInputException("Invalid email format: " + email);
        }
    }

    /**
     * Validates that a number is strictly positive.
     */
    public static void validatePositiveInteger(String fieldName, int value) {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be a positive integer greater than zero.");
        }
    }
}
