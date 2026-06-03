package com.placement.portal.service;

import com.placement.portal.dto.request.AcademicUpdateRequest;
import com.placement.portal.model.Application;
import com.placement.portal.model.Job;
import com.placement.portal.model.Student;
import com.placement.portal.model.User;
import com.placement.portal.repository.ApplicationRepository;
import com.placement.portal.repository.JobRepository;
import com.placement.portal.repository.StudentRepository;
import com.placement.portal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public Student getStudentProfile(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return studentRepository.findByUserId(user.getId())
            .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student updateAcademicDetails(String email, AcademicUpdateRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Academic update request cannot be null");
        }
        
        Student student = getStudentProfile(email);
        
        if (request.getSemester() != null) {
            student.setSemester(String.valueOf(request.getSemester()));
        }
        if (request.getAcademicYear() != null) {
            student.setAcademicYear(request.getAcademicYear());
        }
        if (request.getCgpa() != null) {
            if (request.getCgpa() < 0 || request.getCgpa() > 10) {
                throw new IllegalArgumentException("CGPA must be between 0 and 10");
            }
            student.setCgpa(request.getCgpa());
        }
        if (request.getBacklogs() != null && request.getBacklogs() < 0) {
            throw new IllegalArgumentException("Backlogs cannot be negative");
        }
        student.setBacklogs(request.getBacklogs());
        
        if (request.getSkills() != null) {
            student.setSkills(request.getSkills());
        }
        if (request.getResumeUrl() != null) {
            student.setResumeUrl(request.getResumeUrl());
        }
        
        student.setAcademicVerified(false);
        
        return studentRepository.save(student);
    }

    public List<Job> getAvailableJobs() {
        return jobRepository.findByStatus("APPROVED");
    }

    public Application applyForJob(String email, Long jobId) {
        if (jobId == null || jobId <= 0) {
            throw new IllegalArgumentException("Invalid job ID");
        }
        
        Student student = getStudentProfile(email);
        Job job = jobRepository.findById(jobId)
            .orElseThrow(() -> new RuntimeException("Job not found"));
        
        if (applicationRepository.existsByJobIdAndStudentId(jobId, student.getId())) {
            throw new RuntimeException("Already applied to this job");
        }
        
        // Eligibility check
        if (student.getCgpa() != null && job.getMinCgpa() != null && student.getCgpa() < job.getMinCgpa()) {
            throw new RuntimeException("Not eligible: CGPA too low. Required: " + job.getMinCgpa() + ", Your CGPA: " + student.getCgpa());
        }
        
        if (student.getBacklogs() != null && student.getBacklogs() > 0) {
            throw new RuntimeException("Cannot apply with active backlogs");
        }
        
        Application application = new Application();
        application.setJob(job);
        application.setStudent(student);
        application.setStatus("APPLIED");
        application.setAppliedDate(LocalDateTime.now());
        application.setIsShortlisted(false);
        application.setIsSelected(false);
                
        return applicationRepository.save(application);
    }

    public List<Application> getMyApplications(String email) {
        Student student = getStudentProfile(email);
        return applicationRepository.findByStudentId(student.getId());
    }
}
