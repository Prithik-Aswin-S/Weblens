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

    // 🔥 FIXED: Proper JPA relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    // Website URL to analyze
    @Column(nullable = false, length = 2000)
    private String url;

    @Enumerated(EnumType.STRING)
@Column(nullable = false)
private ScanStatus status;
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
        this.status = ScanStatus.PENDING;
    }

    // Helper methods
    public void markRunning() {
        this.status = ScanStatus.RUNNING;
        this.startedAt = LocalDateTime.now();
    }

    public void markCompleted() {
        this.status = ScanStatus.COMPLETED;
        this.completedAt = LocalDateTime.now();

        if (startedAt != null) {
            this.executionTime =
                    (double) java.time.Duration.between(startedAt, completedAt).toMillis() / 1000.0;
        }
    }

    public void markFailed(String error) {
        this.status = ScanStatus.FAILED;
        this.completedAt = LocalDateTime.now();
        this.errorMessage = error;
    }
}