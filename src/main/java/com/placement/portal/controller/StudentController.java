package com.placement.portal.controller;


import com.placement.portal.dto.request.AcademicUpdateRequest;
import com.placement.portal.model.Application;
import com.placement.portal.model.Job;
import com.placement.portal.model.Student;
import com.placement.portal.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService = new StudentService();

    @GetMapping("/profile")
    public ResponseEntity<Student> getProfile(Authentication authentication) {
        return ResponseEntity.ok(studentService.getStudentProfile(authentication.getName()));
    }

    @PutMapping("/profile/academic")
    public ResponseEntity<Student> updateAcademicDetails(
            @Valid @RequestBody AcademicUpdateRequest request,
            Authentication authentication
    ) {
        return ResponseEntity.ok(studentService.updateAcademicDetails(authentication.getName(), request));
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<Job>> getAvailableJobs() {
        return ResponseEntity.ok(studentService.getAvailableJobs());
    }

    @PostMapping("/jobs/{jobId}/apply")
    public ResponseEntity<Application> applyForJob(
            @PathVariable Long jobId,
            Authentication authentication
    ) {
        return ResponseEntity.ok(studentService.applyForJob(authentication.getName(), jobId));
    }

    @GetMapping("/applications")
    public ResponseEntity<List<Application>> getMyApplications(Authentication authentication) {
        return ResponseEntity.ok(studentService.getMyApplications(authentication.getName()));
    }
}
