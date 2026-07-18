package com.placement.portal.dto.request;

public class RegisterRequest {
    private String email;
    private String password;
    private String name;
    private String role;  // "STUDENT", "ALUMNI", "ADMIN"
    private String otp; // optional OTP for inline verification
    
    // Student fields
    private String rollNo;
    
    // Alumni fields
    private String company;
    private String alumniRole;
    private Integer graduationYear;
    
    // Admin fields
    private String department;
    
    // Getters and Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
    
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    
    public String getAlumniRole() { return alumniRole; }
    public void setAlumniRole(String alumniRole) { this.alumniRole = alumniRole; }
    
    public Integer getGraduationYear() { return graduationYear; }
    public void setGraduationYear(Integer graduationYear) { this.graduationYear = graduationYear; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getOtp() { return otp; }
    public void setOtp(String otp) { this.otp = otp; }
}
