package com.technoworld.studentmanagement.service;

import com.technoworld.studentmanagement.dto.StudentRequest;
import com.technoworld.studentmanagement.dto.StudentResponse;
import com.technoworld.studentmanagement.entity.Student;
import com.technoworld.studentmanagement.exception.DuplicateResourceException;
import com.technoworld.studentmanagement.exception.ResourceNotFoundException;
import com.technoworld.studentmanagement.repository.StudentRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Coordinates CRUD operations and uniqueness checks for student records.
 */
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Persists a new student after verifying email and enrollment number uniqueness.
     */
    @Transactional
    public StudentResponse createStudent(StudentRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        String enrollmentNumber = trimToNull(request.enrollmentNumber());

        ensureUniqueFields(null, normalizedEmail, enrollmentNumber);

        Student student = new Student();
        populateStudent(student, request, normalizedEmail, enrollmentNumber);
        return StudentResponse.fromEntity(studentRepository.save(student));
    }

    /**
     * Lists all students, optionally filtered by course name.
     */
    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents(String course) {
        List<Student> matches = (course != null && !course.isBlank())
                ? studentRepository.findByCourseIgnoreCase(course.trim())
                : studentRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));

        return matches.stream()
                .map(StudentResponse::fromEntity)
                .toList();
    }

    /**
     * Retrieves a single student by primary key.
     */
    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {
        return StudentResponse.fromEntity(requireStudent(id));
    }

    /**
     * Updates an existing student record while preserving uniqueness constraints.
     */
    @Transactional
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = requireStudent(id);
        String normalizedEmail = request.email().trim().toLowerCase();
        String enrollmentNumber = trimToNull(request.enrollmentNumber());

        ensureUniqueFields(id, normalizedEmail, enrollmentNumber);

        populateStudent(student, request, normalizedEmail, enrollmentNumber);
        return StudentResponse.fromEntity(studentRepository.save(student));
    }

    /**
     * Removes a student record by ID if present.
     */
    @Transactional
    public void deleteStudent(Long id) {
        Student student = requireStudent(id);
        studentRepository.delete(student);
    }

    private Student requireStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    private void ensureUniqueFields(Long excludeId, String email, String enrollmentNumber) {
        boolean emailExists = (excludeId == null)
                ? studentRepository.existsByEmailIgnoreCase(email)
                : studentRepository.existsByEmailIgnoreCaseAndIdNot(email, excludeId);
        if (emailExists) {
            throw new DuplicateResourceException("A student with email '" + email + "' already exists");
        }

        if (enrollmentNumber == null) {
            return;
        }

        boolean enrollmentExists = (excludeId == null)
                ? studentRepository.existsByEnrollmentNumberIgnoreCase(enrollmentNumber)
                : studentRepository.existsByEnrollmentNumberIgnoreCaseAndIdNot(enrollmentNumber, excludeId);
        if (enrollmentExists) {
            throw new DuplicateResourceException(
                    "A student with enrollment number '" + enrollmentNumber + "' already exists"
            );
        }
    }

    private void populateStudent(Student target, StudentRequest source, String email, String enrollmentNumber) {
        target.setFirstName(source.firstName().trim());
        target.setLastName(source.lastName().trim());
        target.setEmail(email);
        target.setPhone(trimToNull(source.phone()));
        target.setCourse(source.course().trim());
        target.setEnrollmentNumber(enrollmentNumber);
        target.setDateOfBirth(source.dateOfBirth());
    }

    private String trimToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
