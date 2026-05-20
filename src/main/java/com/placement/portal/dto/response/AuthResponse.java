package com.placement.portal.dto.response;

public class AuthResponse {
    private String token;
    private String role;
    private String email;

    // ========== Constructors ==========
    
    // No-args constructor
    public AuthResponse() {
    }
    
    // All-args constructor
    public AuthResponse(String token, String role, String email) {
        this.token = token;
        this.role = role;
        this.email = email;
    }

    // ========== Getters ==========
    
    public String getToken() {
        return token;
    }
    
    public String getRole() {
        return role;
    }
    
    public String getEmail() {
        return email;
    }

    // ========== Setters ==========
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }

    // ========== toString() Method ==========
    
    @Override
    public String toString() {
        return "AuthResponse{" +
                "token='" + token + '\'' +
                ", role='" + role + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    // ========== equals() Method ==========
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        AuthResponse that = (AuthResponse) o;
        
        if (token != null ? !token.equals(that.token) : that.token != null) return false;
        if (role != null ? !role.equals(that.role) : that.role != null) return false;
        return email != null ? email.equals(that.email) : that.email == null;
    }

    // ========== hashCode() Method ==========
    
    @Override
    public int hashCode() {
        int result = token != null ? token.hashCode() : 0;
        result = 31 * result + (role != null ? role.hashCode() : 0);
        result = 31 * result + (email != null ? email.hashCode() : 0);
        return result;
    }
}