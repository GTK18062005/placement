package com.placement.portal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    // "APPLIED", "SHORTLISTED", "SELECTED", "REJECTED"
    @Column(nullable = false)
    private String status = "APPLIED";

    private LocalDateTime appliedDate;
    
    // ✅ ADD THESE MISSING FIELDS
    private Boolean isShortlisted;
    private Boolean isSelected;
    private LocalDateTime shortlistedAt;
    private LocalDateTime selectedAt;

    // ========== Constructors ==========
    
    public Application() {
        this.appliedDate = LocalDateTime.now();
        this.status = "APPLIED";
        this.isShortlisted = false;
        this.isSelected = false;
    }
    
    public Application(Job job, Student student) {
        this();
        this.job = job;
        this.student = student;
    }

    // ========== Getters ==========
    
    public Long getId() {
        return id;
    }
    
    public Job getJob() {
        return job;
    }
    
    public Student getStudent() {
        return student;
    }
    
    public String getStatus() {
        return status;
    }
    
    public LocalDateTime getAppliedDate() {
        return appliedDate;
    }
    
    // ✅ ADD THESE GETTERS
    public Boolean getIsShortlisted() {
        return isShortlisted;
    }
    
    public Boolean getIsSelected() {
        return isSelected;
    }
    
    public LocalDateTime getShortlistedAt() {
        return shortlistedAt;
    }
    
    public LocalDateTime getSelectedAt() {
        return selectedAt;
    }

    // ========== Setters ==========
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public void setJob(Job job) {
        this.job = job;
    }
    
    public void setStudent(Student student) {
        this.student = student;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void setAppliedDate(LocalDateTime appliedDate) {
        this.appliedDate = appliedDate;
    }
    
    // ✅ ADD THESE SETTERS
    public void setIsShortlisted(Boolean isShortlisted) {
        this.isShortlisted = isShortlisted;
    }
    
    public void setIsSelected(Boolean isSelected) {
        this.isSelected = isSelected;
    }
    
    public void setShortlistedAt(LocalDateTime shortlistedAt) {
        this.shortlistedAt = shortlistedAt;
    }
    
    public void setSelectedAt(LocalDateTime selectedAt) {
        this.selectedAt = selectedAt;
    }
}