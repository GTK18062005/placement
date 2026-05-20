package com.placement.portal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "alumni")
public class Alumni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    private String name;
    private String company;
    private String role;
    private String location;
    private Integer graduationYear;
    private String linkedin;
    private String email;
    private String verificationStatus;
    private Boolean isActive;
    private boolean isVerified = false;

    // Constructors
    public Alumni() {}
    
    public Alumni(User user, String name, String company, String role, String email) {
        this.user = user;
        this.name = name;
        this.company = company;
        this.role = role;
        this.email = email;
        this.isVerified = false;
        this.isActive = true;
    }

    // Getters
    public Long getId() { return id; }
    public User getUser() { return user; }
    public String getName() { return name; }
    public String getCompany() { return company; }
    public String getRole() { return role; }
    public String getLocation() { return location; }
    public Integer getGraduationYear() { return graduationYear; }
    public String getLinkedin() { return linkedin; }
    public String getEmail() { return email; }
    public String getVerificationStatus() { return verificationStatus; }
    public Boolean getIsActive() { return isActive; }
    public boolean isVerified() { return isVerified; }
 // In Alumni.java - Add this method
    public void setJobRole(String jobRole) {
        this.role = jobRole;
    }

    // Also add getJobRole() for consistency
    public String getJobRole() {
        return this.role;
    }
    // Setters
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setName(String name) { this.name = name; }
    public void setCompany(String company) { this.company = company; }
    public void setRole(String role) { this.role = role; }
    public void setLocation(String location) { this.location = location; }
    public void setGraduationYear(Integer graduationYear) { this.graduationYear = graduationYear; }
    public void setLinkedin(String linkedin) { this.linkedin = linkedin; }
    public void setEmail(String email) { this.email = email; }
    public void setVerificationStatus(String verificationStatus) { this.verificationStatus = verificationStatus; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    public void setVerified(boolean verified) { isVerified = verified; }
}