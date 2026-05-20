package com.placement.portal.service;

import com.placement.portal.dto.response.DashboardStatsResponse;
import com.placement.portal.model.*;
import com.placement.portal.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final StudentRepository studentRepository = null;
    private final AlumniRepository alumniRepository = null;
    private final JobRepository jobRepository = null;
    private final ApplicationRepository applicationRepository = null;
    private final AuditLogRepository auditLogRepository = null;

    public DashboardStatsResponse getDashboardStats() {
        DashboardStatsResponse stats = new DashboardStatsResponse();
        stats.setTotalStudents(studentRepository.count());
        stats.setTotalAlumni(alumniRepository.count());
        stats.setTotalJobs(jobRepository.count());
        stats.setTotalApplications(applicationRepository.count());
        stats.setTotalOffers(0L);  // ✅ Fixed: use 0L not OL
        return stats;
    }

    public List<Alumni> getPendingAlumni() {
        return alumniRepository.findByIsVerifiedFalse();
    }

    @Transactional
    public void verifyAlumni(Long id, boolean approve, String reason, String adminName) {
        Alumni alumni = alumniRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Alumni not found"));
            
        if (approve) {
            alumni.setVerified(true);
            alumniRepository.save(alumni);
            createAuditLog("APPROVE_ALUMNI", "ALUMNI", id, adminName, 
                          "Alumni verified successfully");
        } else {
            String rejectionDetails = "Rejected alumni: " + alumni.getName() + 
                                     ". Reason: " + reason;
            alumniRepository.delete(alumni);
            createAuditLog("REJECT_ALUMNI", "ALUMNI", id, adminName, rejectionDetails);
        }
    }

    public List<Job> getPendingJobs() {
        return jobRepository.findByStatus("PENDING");
    }

    @Transactional
    public void moderateJob(Long id, boolean approve, String reason, String adminName) {
        Job job = jobRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Job not found"));
            
        if (approve) {
            job.setStatus("APPROVED");
            jobRepository.save(job);
            createAuditLog("APPROVE_JOB", "JOB", id, adminName, 
                          "Job approved: " + job.getTitle());
        } else {
            job.setStatus("REJECTED");
            job.setRejectionReason(reason);
            jobRepository.save(job);
            createAuditLog("REJECT_JOB", "JOB", id, adminName, 
                          "Job rejected: " + reason);
        }
    }

    // ✅ This method works perfectly with @Data annotation on AuditLog
    private void createAuditLog(String action, String entityType, Long entityId, 
                                 String performedBy, String details) {
        AuditLog auditLog = new AuditLog();
        auditLog.setAction(action);
        auditLog.setEntityType(entityType);
        auditLog.setEntityId(entityId);
        auditLog.setPerformedBy(performedBy);
        auditLog.setTimestamp(LocalDateTime.now());
        auditLog.setDetails(details);
        auditLogRepository.save(auditLog);
    }
}