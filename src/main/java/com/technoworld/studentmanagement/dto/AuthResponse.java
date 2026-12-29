package com.technoworld.studentmanagement.dto;

/**
 * Response payload returned after successful registration or login.
 */
public record AuthResponse(
        String token,
        String tokenType,
        Long userId,
        String name,
        String email,
        String message
) {
}
