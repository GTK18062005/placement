package com.placement.portal.controller;

import com.placement.portal.dto.request.JobPostRequest;
import com.placement.portal.model.Job;
import com.placement.portal.service.AlumniService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumni")
@RequiredArgsConstructor
public class AlumniController {

    private final AlumniService alumniService = new AlumniService();

    @PostMapping("/jobs")
    public ResponseEntity<Job> postJob(
            @Valid @RequestBody JobPostRequest request,
            Authentication authentication
    ) {
        return ResponseEntity.ok(alumniService.postJob(request, authentication.getName()));
    }

    @GetMapping("/jobs/me")
    public ResponseEntity<List<Job>> getMyJobs(Authentication authentication) {
        return ResponseEntity.ok(alumniService.getMyPostedJobs(authentication.getName()));
    }
}
