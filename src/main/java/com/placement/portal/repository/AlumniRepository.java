package com.placement.portal.repository;

import com.placement.portal.model.Alumni;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface AlumniRepository extends JpaRepository<Alumni, Long> {
    Optional<Alumni> findByEmail(String email);  // ✅ String parameter
    Optional<Alumni> findByUserId(Long userId);  // ✅ Long parameter
    List<Alumni> findByIsVerifiedFalse();  // ✅ No parameters
    List<Alumni> findByVerificationStatus(String status);  // ✅ String parameter
}