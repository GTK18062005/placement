package com.placement.portal.dto.response;

public class DashboardStatsResponse {
    private long totalStudents;
    private long totalAlumni;
    private long totalJobs;
    private long totalApplications;
    private long totalOffers;

    // ========== Constructors ==========
    
    // No-args constructor
    public DashboardStatsResponse() {
    }
    
    // All-args constructor
    public DashboardStatsResponse(long totalStudents, long totalAlumni, long totalJobs, 
                                   long totalApplications, long totalOffers) {
        this.totalStudents = totalStudents;
        this.totalAlumni = totalAlumni;
        this.totalJobs = totalJobs;
        this.totalApplications = totalApplications;
        this.totalOffers = totalOffers;
    }
    
    // ========== Getters ==========
    
    public long getTotalStudents() {
        return totalStudents;
    }
    
    public long getTotalAlumni() {
        return totalAlumni;
    }
    
    public long getTotalJobs() {
        return totalJobs;
    }
    
    public long getTotalApplications() {
        return totalApplications;
    }
    
    public long getTotalOffers() {
        return totalOffers;
    }
    
    // ========== Setters ==========
    
    public void setTotalStudents(long totalStudents) {
        this.totalStudents = totalStudents;
    }
    
    public void setTotalAlumni(long totalAlumni) {
        this.totalAlumni = totalAlumni;
    }
    
    public void setTotalJobs(long totalJobs) {
        this.totalJobs = totalJobs;
    }
    
    public void setTotalApplications(long totalApplications) {
        this.totalApplications = totalApplications;
    }
    
    public void setTotalOffers(long totalOffers) {
        this.totalOffers = totalOffers;
    }
    
    // ========== toString() Method ==========
    
    @Override
    public String toString() {
        return "DashboardStatsResponse{" +
                "totalStudents=" + totalStudents +
                ", totalAlumni=" + totalAlumni +
                ", totalJobs=" + totalJobs +
                ", totalApplications=" + totalApplications +
                ", totalOffers=" + totalOffers +
                '}';
    }
    
    // ========== equals() Method ==========
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        DashboardStatsResponse that = (DashboardStatsResponse) o;
        
        if (totalStudents != that.totalStudents) return false;
        if (totalAlumni != that.totalAlumni) return false;
        if (totalJobs != that.totalJobs) return false;
        if (totalApplications != that.totalApplications) return false;
        return totalOffers == that.totalOffers;
    }
    
    // ========== hashCode() Method ==========
    
    @Override
    public int hashCode() {
        int result = (int) (totalStudents ^ (totalStudents >>> 32));
        result = 31 * result + (int) (totalAlumni ^ (totalAlumni >>> 32));
        result = 31 * result + (int) (totalJobs ^ (totalJobs >>> 32));
        result = 31 * result + (int) (totalApplications ^ (totalApplications >>> 32));
        result = 31 * result + (int) (totalOffers ^ (totalOffers >>> 32));
        return result;
    }
}