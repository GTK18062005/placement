package com.placement.portal.dto.request;

public class JobPostRequest {
    
    private String title;
    private String company;
    private String description;
    private Double minCgpa;
    private Integer reqSemester;
    private boolean isOfficial;
    private String location;
    private String employmentType;
    
    // ========== Constructors ==========
    public JobPostRequest() {}
    
    public JobPostRequest(String title, String company, String description, 
                          Double minCgpa, Integer reqSemester, boolean isOfficial) {
        this.title = title;
        this.company = company;
        this.description = description;
        this.minCgpa = minCgpa;
        this.reqSemester = reqSemester;
        this.isOfficial = isOfficial;
    }
    
    // ========== Getters (Return specific types, NOT Object) ==========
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
    
    public boolean isOfficial() {
        return isOfficial;
    }
    
    public String getLocation() {
        return location;
    }
    
    public String getEmploymentType() {
        return employmentType;
    }
    
    // ========== Setters ==========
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
    
    public void setIsOfficial(boolean isOfficial) {
        this.isOfficial = isOfficial;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }
}