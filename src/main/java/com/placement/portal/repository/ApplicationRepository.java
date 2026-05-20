package com.placement.portal.repository;

import com.placement.portal.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStudentId(Long studentId);  // ✅ Long parameter
    List<Application> findByJobId(Long jobId);  // ✅ Long parameter
    boolean existsByJobIdAndStudentId(Long jobId, Long studentId);  // ✅ Long parameters
    Optional<Application> findByJobIdAndStudentId(Long jobId, Long studentId);  // ✅ Long parameters
}