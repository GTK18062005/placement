package com.placement.portal.controller;

import com.placement.portal.dto.response.DashboardStatsResponse;
import com.placement.portal.model.Alumni;
import com.placement.portal.model.Job;
import com.placement.portal.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService = new AdminService();

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardStatsResponse> getDashboardStats() {
        return ResponseEntity.ok(adminService.getDashboardStats());
    }

    @GetMapping("/alumni/pending")
    public ResponseEntity<List<Alumni>> getPendingAlumni() {
        return ResponseEntity.ok(adminService.getPendingAlumni());
    }

    @PostMapping("/alumni/{id}/verify")
    public ResponseEntity<String> verifyAlumni(
            @PathVariable Long id,
            @RequestBody Map<String, Object> body,
            Authentication authentication
    ) {
        boolean approve = (Boolean) body.get("approve");
        String reason = (String) body.getOrDefault("reason", "");
        adminService.verifyAlumni(id, approve, reason, authentication.getName());
        return ResponseEntity.ok("Alumni verification processed");
    }

    @GetMapping("/jobs/pending")
    public ResponseEntity<List<Job>> getPendingJobs() {
        return ResponseEntity.ok(adminService.getPendingJobs());
    }

    @PostMapping("/jobs/{id}/moderate")
    public ResponseEntity<String> moderateJob(
            @PathVariable Long id,
            @RequestBody Map<String, Object> body,
            Authentication authentication
    ) {
        boolean approve = (Boolean) body.get("approve");
        String reason = (String) body.getOrDefault("reason", "");
        adminService.moderateJob(id, approve, reason, authentication.getName());
        return ResponseEntity.ok("Job moderation processed");
    }
}
