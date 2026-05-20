package com.placement.portal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;
    
    private String company;

    @Column(length = 2000)
    private String description;
    
    private Double minCgpa;
    private Integer reqSemester;
    
    private LocalDateTime expiryDate;
    private LocalDateTime postedDate;

    @Column(nullable = false)
    private String status = "PENDING";

    private String rejectionReason;

    @ManyToOne
    @JoinColumn(name = "posted_by_user_id")
    private User postedBy;
    
    private boolean isOfficial = false;
    
    private String location;
    private String employmentType;
    private String requiredSkills;
    private LocalDateTime approvedAt;
    private String approvedBy;

    // ========== Constructors ==========
    
    public Job() {
        this.postedDate = LocalDateTime.now();
        this.status = "PENDING";
        this.isOfficial = false;
    }
    
    public Job(String title, String company, String description, Double minCgpa, 
               Integer reqSemester, User postedBy) {
        this.title = title;
        this.company = company;
        this.description = description;
        this.minCgpa = minCgpa;
        this.reqSemester = reqSemester;
        this.postedBy = postedBy;
        this.postedDate = LocalDateTime.now();
        this.status = "PENDING";
        this.isOfficial = false;
    }

    // ========== Getters ==========
    
    public Long getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getCompany() {
        return company;
    }
    
    public String getDescription() {
        return description;
    }
    
    public Double getMinCgpa() {
        return minCgpa;
    }
    
    public Integer getReqSemester() {
        return reqSemester;
    }
    
    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }
    
    public LocalDateTime getPostedDate() {
        return postedDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public String getRejectionReason() {
        return rejectionReason;
    }
    
    public User getPostedBy() {
        return postedBy;
    }
    
    public boolean isOfficial() {
        return isOfficial;
    }
    
    public String getLocation() {
        return location;
    }
    
    public String getEmploymentType() {
        return employmentType;
    }
    
    public String getRequiredSkills() {
        return requiredSkills;
    }
    
    public LocalDateTime getApprovedAt() {
        return approvedAt;
    }
    
    public String getApprovedBy() {
        return approvedBy;
    }

    // ========== Setters ==========
    
    public void setId(Long id) {
        this.id = id;
    }
    
    // ✅ ADDED THE MISSING setTitle METHOD
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setCompany(String company) {
        this.company = company;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public void setMinCgpa(Double minCgpa) {
        this.minCgpa = minCgpa;
    }
    
    public void setReqSemester(Integer reqSemester) {
        this.reqSemester = reqSemester;
    }
    
    public void setExpiryDate(LocalDateTime expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public void setPostedDate(LocalDateTime postedDate) {
        this.postedDate = postedDate;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
    
    public void setPostedBy(User postedBy) {
        this.postedBy = postedBy;
    }
    
    public void setIsOfficial(boolean isOfficial) {
        this.isOfficial = isOfficial;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }
    
    public void setRequiredSkills(String requiredSkills) {
        this.requiredSkills = requiredSkills;
    }
    
    public void setApprovedAt(LocalDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }
    
    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }

    // ========== Helper Methods ==========
    
    public boolean isPending() {
        return "PENDING".equals(status);
    }
    
    public boolean isApproved() {
        return "APPROVED".equals(status);
    }
    
    public boolean isRejected() {
        return "REJECTED".equals(status);
    }
    
    public boolean isExpired() {
        return expiryDate != null && expiryDate.isBefore(LocalDateTime.now());
    }
    
    public boolean isActive() {
        return isApproved() && !isExpired();
    }
    
    public void approve(String adminName) {
        this.status = "APPROVED";
        this.approvedAt = LocalDateTime.now();
        this.approvedBy = adminName;
    }
    
    public void reject(String reason, String adminName) {
        this.status = "REJECTED";
        this.rejectionReason = reason;
        this.approvedBy = adminName;
        this.approvedAt = LocalDateTime.now();
    }
    
    public boolean isEligibleForStudent(Student student) {
        if (minCgpa != null && student.getCgpa() < minCgpa) {
            return false;
        }
        if (reqSemester != null && !String.valueOf(reqSemester).equals(student.getSemester())) {
            return false;
        }
        return true;
    }
    
    public String getStatusBadge() {
        switch (status) {
            case "APPROVED": return "success";
            case "PENDING": return "warning";
            case "REJECTED": return "danger";
            default: return "secondary";
        }
    }

    // ========== toString() Method ==========
    
    @Override
    public String toString() {
        return "Job{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", company='" + company + '\'' +
                ", minCgpa=" + minCgpa +
                ", reqSemester=" + reqSemester +
                ", status='" + status + '\'' +
                ", isOfficial=" + isOfficial +
                ", postedDate=" + postedDate +
                '}';
    }

    // ========== equals() and hashCode() ==========
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        Job job = (Job) o;
        
        if (id != null ? !id.equals(job.id) : job.id != null) return false;
        if (title != null ? !title.equals(job.title) : job.title != null) return false;
        return company != null ? company.equals(job.company) : job.company == null;
    }
    
    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + (title != null ? title.hashCode() : 0);
        result = 31 * result + (company != null ? company.hashCode() : 0);
        return result;
    }
}