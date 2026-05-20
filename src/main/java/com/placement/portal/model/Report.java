package com.placement.portal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reportedEntityType; // "JOB", "ALUMNI"
    private Long reportedEntityId;
    
    private String reason;
    
    @ManyToOne
    @JoinColumn(name = "reported_by_user_id")
    private User reportedBy;

    // "PENDING", "RESOLVED", "DISMISSED"
    private String status = "PENDING";
    
    private LocalDateTime timestamp;
}
