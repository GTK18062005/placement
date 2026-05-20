package com.placement.portal.service;

import com.placement.portal.dto.request.AcademicUpdateRequest;
import com.placement.portal.model.Application;
import com.placement.portal.model.Job;
import com.placement.portal.model.Student;
import com.placement.portal.model.User;
import com.placement.portal.repository.ApplicationRepository;
import com.placement.portal.repository.JobRepository;
import com.placement.portal.repository.*;
import com.placement.portal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository = null;
    private final UserRepository userRepository = null;
    private final JobRepository jobRepository = null;
    private final ApplicationRepository applicationRepository = null;

    public Student getStudentProfile(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return studentRepository.findByUserId(user.getId())
            .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student updateAcademicDetails(String email, AcademicUpdateRequest request) {
        Student student = getStudentProfile(email);
        
        student.setSemester(String.valueOf(request.getSemester()));
        student.setAcademicYear(request.getAcademicYear());
        student.setCgpa(request.getCgpa());
        student.setBacklogs(request.getBacklogs());
        student.setSkills(request.getSkills());
        student.setResumeUrl(request.getResumeUrl());
        
        // When updating, we might want to reset verification status so admin checks again
        student.setAcademicVerified(false);
        
        return studentRepository.save(student);
    }

    public List<Job> getAvailableJobs() {
        return jobRepository.findByStatus("APPROVED");
    }

    public Application applyForJob(String email, Long jobId) {
        Student student = getStudentProfile(email);
        Job job = jobRepository.findById(jobId)
            .orElseThrow(() -> new RuntimeException("Job not found"));
        
        if (applicationRepository.existsByJobIdAndStudentId(jobId, student.getId())) {
            throw new RuntimeException("Already applied to this job");
        }
        
        // Simple eligibility check
        if (student.getCgpa() != null && job.getMinCgpa() != null && student.getCgpa() < job.getMinCgpa()) {
            throw new RuntimeException("Not eligible: CGPA too low");
        }
        
        // Create Application without builder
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