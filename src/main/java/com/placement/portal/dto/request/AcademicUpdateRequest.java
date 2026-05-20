package com.placement.portal.dto.request;

import jakarta.validation.constraints.NotNull;

public class AcademicUpdateRequest {
    
    @NotNull
    private Integer semester;
    
    @NotNull
    private String academicYear;
    
    @NotNull
    private Double cgpa;
    
    @NotNull
    private Integer backlogs;
    
    private String skills;
    private String resumeUrl;
    
    // Constructors
    public AcademicUpdateRequest() {}
    
    public AcademicUpdateRequest(Integer semester, String academicYear, Double cgpa, 
                                 Integer backlogs, String skills, String resumeUrl) {
        this.semester = semester;
        this.academicYear = academicYear;
        this.cgpa = cgpa;
        this.backlogs = backlogs;
        this.skills = skills;
        this.resumeUrl = resumeUrl;
    }
    
    // Getters
    public Integer getSemester() { return semester; }
    public String getAcademicYear() { return academicYear; }
    public Double getCgpa() { return cgpa; }
    public Integer getBacklogs() { return backlogs; }
    public String getSkills() { return skills; }
    public String getResumeUrl() { return resumeUrl; }
    
    // Setters
    public void setSemester(Integer semester) { this.semester = semester; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public void setCgpa(Double cgpa) { this.cgpa = cgpa; }
    public void setBacklogs(Integer backlogs) { this.backlogs = backlogs; }
    public void setSkills(String skills) { this.skills = skills; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }
}