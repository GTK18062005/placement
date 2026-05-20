package com.placement.portal.repository;

import com.placement.portal.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByStatus(String status);  // ✅ String parameter
    List<Job> findByPostedById(Long userId);  // ✅ Long parameter
    List<Job> findByStatusAndIsOfficial(String status, boolean isOfficial);  // ✅ Correct types
    Optional<Job> findById(Long id);  // ✅ Long parameter
}