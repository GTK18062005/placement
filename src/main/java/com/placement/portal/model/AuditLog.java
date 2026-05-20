package com.placement.portal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action; // e.g. "APPROVE_JOB", "REJECT_ALUMNI"
    
    private String entityType; // e.g. "JOB", "ALUMNI"
    
    private Long entityId;
    
    private String performedBy; // Email or name of admin
    
    private LocalDateTime timestamp;
    
    private String details;

    // ========== Constructors ==========
    
    // No-args constructor (required by JPA)
    public AuditLog() {
    }
    
    // All-args constructor
    public AuditLog(Long id, String action, String entityType, Long entityId, 
                    String performedBy, LocalDateTime timestamp, String details) {
        this.id = id;
        this.action = action;
        this.entityType = entityType;
        this.entityId = entityId;
        this.performedBy = performedBy;
        this.timestamp = timestamp;
        this.details = details;
    }
    
    // Constructor without ID (for creating new logs)
    public AuditLog(String action, String entityType, Long entityId, 
                    String performedBy, LocalDateTime timestamp, String details) {
        this.action = action;
        this.entityType = entityType;
        this.entityId = entityId;
        this.performedBy = performedBy;
        this.timestamp = timestamp;
        this.details = details;
    }

    // ========== Getters ==========
    
    public Long getId() {
        return id;
    }

    public String getAction() {
        return action;
    }

    public String getEntityType() {
        return entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getDetails() {
        return details;
    }

    // ========== Setters ==========
    
    public void setId(Long id) {
        this.id = id;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    // ========== toString() Method ==========
    
    @Override
    public String toString() {
        return "AuditLog{" +
                "id=" + id +
                ", action='" + action + '\'' +
                ", entityType='" + entityType + '\'' +
                ", entityId=" + entityId +
                ", performedBy='" + performedBy + '\'' +
                ", timestamp=" + timestamp +
                ", details='" + details + '\'' +
                '}';
    }

    // ========== equals() and hashCode() Methods ==========
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        AuditLog auditLog = (AuditLog) o;
        
        if (id != null ? !id.equals(auditLog.id) : auditLog.id != null) return false;
        if (action != null ? !action.equals(auditLog.action) : auditLog.action != null) return false;
        if (entityType != null ? !entityType.equals(auditLog.entityType) : auditLog.entityType != null)
            return false;
        if (entityId != null ? !entityId.equals(auditLog.entityId) : auditLog.entityId != null)
            return false;
        if (performedBy != null ? !performedBy.equals(auditLog.performedBy) : auditLog.performedBy != null)
            return false;
        if (timestamp != null ? !timestamp.equals(auditLog.timestamp) : auditLog.timestamp != null)
            return false;
        return details != null ? details.equals(auditLog.details) : auditLog.details == null;
    }

    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + (action != null ? action.hashCode() : 0);
        result = 31 * result + (entityType != null ? entityType.hashCode() : 0);
        result = 31 * result + (entityId != null ? entityId.hashCode() : 0);
        result = 31 * result + (performedBy != null ? performedBy.hashCode() : 0);
        result = 31 * result + (timestamp != null ? timestamp.hashCode() : 0);
        result = 31 * result + (details != null ? details.hashCode() : 0);
        return result;
    }
}