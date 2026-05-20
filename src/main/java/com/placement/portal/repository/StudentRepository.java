package com.placement.portal.repository;

import com.placement.portal.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);  // ✅ String parameter
    Optional<Student> findByRollNumber(String rollNumber);  // ✅ String parameter
    Optional<Student> findByUserId(Long userId);  // ✅ Long parameter
    List<Student> findByAcademicVerifiedFalse();  // ✅ No parameters
    List<Student> findByIsActiveTrue();  // ✅ No parameters
}