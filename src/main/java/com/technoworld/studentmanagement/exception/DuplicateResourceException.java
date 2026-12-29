package com.technoworld.studentmanagement.exception;

/**
 * Thrown when creating or updating a resource conflicts with an existing unique field.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
