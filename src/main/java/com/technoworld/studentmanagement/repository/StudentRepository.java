package com.technoworld.studentmanagement.repository;

import com.technoworld.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * JPA repository for CRUD and lookup operations on students.
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);

    boolean existsByEnrollmentNumberIgnoreCase(String enrollmentNumber);

    boolean existsByEnrollmentNumberIgnoreCaseAndIdNot(String enrollmentNumber, Long id);

    List<Student> findByCourseIgnoreCase(String course);
}
