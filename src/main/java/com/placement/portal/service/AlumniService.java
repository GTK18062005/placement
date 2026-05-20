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

    private final JobRepository jobRepository = null;
    private final UserRepository userRepository = null;

    public Job postJob(JobPostRequest request, String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Job job = new Job();
        job.setTitle(request.getTitle());      // ✅ Now returns String
        job.setCompany(request.getCompany());  // ✅ Now returns String
        job.setDescription(request.getDescription()); // ✅ Now returns String
        job.setMinCgpa(request.getMinCgpa());  // ✅ Now returns Double
        job.setReqSemester(request.getReqSemester()); // ✅ Now returns Integer
        
        String status = user.getRole().equals("ADMIN") ? "APPROVED" : "PENDING";
        job.setStatus(status);
        
        job.setPostedBy(user);
        job.setPostedDate(LocalDateTime.now());
        job.setIsOfficial(request.isOfficial()); // ✅ Now returns boolean
        
        return jobRepository.save(job);
    }

    public List<Job> getMyPostedJobs(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return jobRepository.findByPostedById(user.getId());
    }
}