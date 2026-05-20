package com.placement.portal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "students")
public class Student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    private String name;
    private String rollNumber;
    private String email;
    private String role;
    private String verificationStatus;
    private Boolean isActive;
    private Boolean academicVerified;
    private String semester;
    private String academicYear;
    private Double cgpa;
    private Integer backlogs;
    private String resumeUrl;
    private String skills;
    private String projects;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // ========== Constructors ==========
    
    public Student() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.isActive = true;
        this.academicVerified = false;
        this.verificationStatus = User.VERIFICATION_PENDING;
        this.role = User.ROLE_STUDENT;
    }
    
    public Student(User user, String name, String rollNumber, String email) {
        this.user = user;
        this.name = name;
        this.rollNumber = rollNumber;
        this.email = email;
        this.role = User.ROLE_STUDENT;
        this.verificationStatus = User.VERIFICATION_PENDING;
        this.isActive = true;
        this.academicVerified = false;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    // ========== Getters ==========
    
    public Long getId() {
        return id;
    }
    
    public User getUser() {
        return user;
    }
    
    public String getName() {
        return name;
    }
    
    public String getRollNumber() {
        return rollNumber;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getRole() {
        return role;
    }
    
    public String getVerificationStatus() {
        return verificationStatus;
    }
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public Boolean getAcademicVerified() {
        return academicVerified;
    }
    
    public String getSemester() {
        return semester;
    }
    
    public String getAcademicYear() {
        return academicYear;
    }
    
    public Double getCgpa() {
        return cgpa;
    }
    
    public Integer getBacklogs() {
        return backlogs;
    }
    
    public String getResumeUrl() {
        return resumeUrl;
    }
    
    public String getSkills() {
        return skills;
    }
    
    public String getProjects() {
        return projects;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    // ========== Setters ==========
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public void setVerificationStatus(String verificationStatus) {
        this.verificationStatus = verificationStatus;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public void setAcademicVerified(Boolean academicVerified) {
        this.academicVerified = academicVerified;
    }
    
    // ✅ FIXED: This method now correctly sets academicVerified
    public void setVerified(boolean verified) {
        this.academicVerified = verified;
    }
    
    public void setSemester(String semester) {
        this.semester = semester;
    }
    
    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }
    
    public void setCgpa(Double cgpa) {
        this.cgpa = cgpa;
    }
    
    public void setBacklogs(Integer backlogs) {
        this.backlogs = backlogs;
    }
    
    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }
    
    public void setSkills(String skills) {
        this.skills = skills;
    }
    
    public void setProjects(String projects) {
        this.projects = projects;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    // ========== Helper Methods ==========
    
    public boolean isEligibleForJob(Double requiredCgpa, String requiredSemester) {
        if (cgpa == null) return false;
        if (requiredCgpa != null && cgpa < requiredCgpa) return false;
        if (requiredSemester != null && !requiredSemester.equals(semester)) return false;
        return true;
    }
    
    public boolean hasBacklogs() {
        return backlogs != null && backlogs > 0;
    }
    
    public boolean isProfileComplete() {
        return name != null && rollNumber != null && email != null && cgpa != null;
    }
    
    public String getAcademicSummary() {
        return String.format("%s - Semester %s, CGPA: %.2f, Backlogs: %d", 
                            rollNumber, semester, cgpa, backlogs);
    }
    
    // ========== toString() Method ==========
    
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rollNumber='" + rollNumber + '\'' +
                ", email='" + email + '\'' +
                ", semester='" + semester + '\'' +
                ", cgpa=" + cgpa +
                ", backlogs=" + backlogs +
                ", academicVerified=" + academicVerified +
                ", isActive=" + isActive +
                '}';
    }
    
    // ========== equals() and hashCode() ==========
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        Student student = (Student) o;
        
        if (id != null ? !id.equals(student.id) : student.id != null) return false;
        if (rollNumber != null ? !rollNumber.equals(student.rollNumber) : student.rollNumber != null)
            return false;
        return email != null ? email.equals(student.email) : student.email == null;
    }
    
    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + (rollNumber != null ? rollNumber.hashCode() : 0);
        result = 31 * result + (email != null ? email.hashCode() : 0);
        return result;
    }
}