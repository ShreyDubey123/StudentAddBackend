package com.technoworld.studentmanagement.dto;

import com.technoworld.studentmanagement.entity.Student;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Response payload representing a student record.
 */
public record StudentResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String course,
        String enrollmentNumber,
        LocalDate dateOfBirth,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static StudentResponse fromEntity(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPhone(),
                student.getCourse(),
                student.getEnrollmentNumber(),
                student.getDateOfBirth(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );
    }
}
