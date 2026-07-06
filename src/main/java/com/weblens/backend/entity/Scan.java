package com.weblens.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "scans")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Scan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to Project
    @Column(name = "project_id", nullable = false)
    private Long projectId;

    // Website URL to analyze
    @Column(nullable = false, length = 2000)
    private String url;

    // Scan status lifecycle
    @Column(nullable = false)
    private String status;
    // PENDING, RUNNING, COMPLETED, FAILED

    // Timing info
    private LocalDateTime startedAt;

    private LocalDateTime completedAt;

    // Performance metric
    private Double executionTime;

    // If anything fails
    @Column(length = 2000)
    private String errorMessage;

    // Auto set when created
    @PrePersist
    public void onCreate() {
        this.startedAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    // Helper methods (VERY useful for service layer)
    public void markRunning() {
        this.status = "RUNNING";
        this.startedAt = LocalDateTime.now();
    }

    public void markCompleted() {
        this.status = "COMPLETED";
        this.completedAt = LocalDateTime.now();

        if (startedAt != null) {
            this.executionTime =
                    (double) java.time.Duration.between(startedAt, completedAt).toMillis() / 1000.0;
        }
    }

    public void markFailed(String error) {
        this.status = "FAILED";
        this.completedAt = LocalDateTime.now();
        this.errorMessage = error;
    }
}