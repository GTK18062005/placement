package com.placement.portal.service;

import com.placement.portal.dto.request.JobPostRequest;
import com.placement.portal.model.Job;
import com.placement.portal.model.User;
import com.placement.portal.repository.JobRepository;
import com.placement.portal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AlumniService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public Job postJob(JobPostRequest request, String email) {
        if (request == null) {
            throw new IllegalArgumentException("Job post request cannot be null");
        }
        
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Job title is required");
        }
        
        if (request.getCompany() == null || request.getCompany().trim().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!user.getRole().equals("ALUMNI") && !user.getRole().equals("ADMIN")) {
            throw new RuntimeException("Only Alumni and Admins can post jobs");
        }
        
        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setCompany(request.getCompany());
        job.setDescription(request.getDescription());
        job.setMinCgpa(request.getMinCgpa());
        job.setReqSemester(request.getReqSemester());
        
        String status = user.getRole().equals("ADMIN") ? "APPROVED" : "PENDING";
        job.setStatus(status);
        
        job.setPostedBy(user);
        job.setPostedDate(LocalDateTime.now());
        job.setIsOfficial(request.isOfficial());
        
        return jobRepository.save(job);
    }

    public List<Job> getMyPostedJobs(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return jobRepository.findByPostedById(user.getId());
    }
}
