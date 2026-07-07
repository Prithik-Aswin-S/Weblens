package com.weblens.backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "scan_results")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScanResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "scan_id", nullable = false)
    private Scan scan;

    // =========================
    // HTML Analysis
    // =========================

    private String title;

    @Column(length = 1000)
    private String metaDescription;

    private String metaKeywords;

    private String htmlVersion;

    private Integer pageSize;

    private Integer scriptsCount;

    private Integer imagesCount;

    private Integer linksCount;

    @Column(length = 2000)
    private String technologies;

    // =========================
    // Security Analysis
    // =========================

    private Boolean https;

    private Boolean contentSecurityPolicy;

    private Boolean strictTransportSecurity;

    private Boolean xFrameOptions;

    private Boolean xContentTypeOptions;

    private Boolean referrerPolicy;

    private Boolean permissionsPolicy;

    // =========================
    // Overall Analysis
    // =========================

    private Integer overallScore;

    private String grade;

    // =========================
    // Audit
    // =========================

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}