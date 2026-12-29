package com.technoworld.studentmanagement.exception;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Standard error payload returned by the REST API.
 */
public record ApiErrorResponse(
        int status,
        String error,
        String message,
        Map<String, String> fieldErrors,
        LocalDateTime timestamp
) {
    public ApiErrorResponse(int status, String error, String message) {
        this(status, error, message, Map.of(), LocalDateTime.now());
    }

    public ApiErrorResponse(int status, String error, String message, Map<String, String> fieldErrors) {
        this(status, error, message, fieldErrors, LocalDateTime.now());
    }
}
