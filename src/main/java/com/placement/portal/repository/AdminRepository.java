package com.placement.portal.repository;

import com.placement.portal.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Optional<Admin> findByEmail(String email);  // ✅ String parameter
    Optional<Admin> findByUserId(Long userId);  // ✅ Long parameter
}