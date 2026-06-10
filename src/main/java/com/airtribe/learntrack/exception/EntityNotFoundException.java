package com.airtribe.learntrack.exception;

/**
 * Custom exception thrown when a requested entity (Student, Course, Trainer, or Enrollment)
 * cannot be found in the system.
 */
public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}
