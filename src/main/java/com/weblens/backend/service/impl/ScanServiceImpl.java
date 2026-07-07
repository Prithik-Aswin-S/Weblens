package com.weblens.backend.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.weblens.backend.entity.Project;
import com.weblens.backend.entity.Scan;
import com.weblens.backend.entity.ScanResult;
import com.weblens.backend.repository.ProjectRepository;
import com.weblens.backend.repository.ScanRepository;
import com.weblens.backend.repository.ScanResultRepository;
import com.weblens.backend.service.ScanService;
import com.weblens.backend.util.UrlValidator;
import com.weblens.backend.util.scanner.ScannerEngine;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ScanServiceImpl implements ScanService {

    private final ScanResultRepository scanResultRepository;
    private final ScanRepository scanRepository;
    private final ProjectRepository projectRepository;

    @Override
    public Scan startScan(Scan scan) {

        // Validate URL
        if (!UrlValidator.isValid(scan.getUrl())) {
            throw new RuntimeException("Invalid URL");
        }

        // Fetch Project
        Project project = projectRepository.findById(scan.getProject().getId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        scan.setProject(project);

        // Save initial scan
        scan.markRunning();
        Scan savedScan = scanRepository.save(scan);

        try {

            System.out.println("🚀 Scanning: " + scan.getUrl());

            Map<String, Object> data = ScannerEngine.scan(scan.getUrl());

            System.out.println("📊 Result: " + data);

            if ("FAILED".equals(data.get("status"))) {
                savedScan.markFailed((String) data.get("error"));
                return scanRepository.save(savedScan);
            }

            ScanResult result = ScanResult.builder()

                    .scan(savedScan)

                    // HTML Analysis
                    .title((String) data.get("title"))
                    .metaDescription((String) data.get("metaDescription"))
                    .metaKeywords((String) data.get("metaKeywords"))
                    .htmlVersion((String) data.get("htmlVersion"))
                    .pageSize((Integer) data.get("pageSize"))
                    .scriptsCount((Integer) data.get("scriptsCount"))
                    .imagesCount((Integer) data.get("imagesCount"))
                    .linksCount((Integer) data.get("linksCount"))

                    // Technologies
                    .technologies(String.join(", ", (List<String>) data.get("technologies")))

                    // Security
                    .https((Boolean) data.get("https"))
                    .contentSecurityPolicy((Boolean) data.get("contentSecurityPolicy"))
                    .strictTransportSecurity((Boolean) data.get("strictTransportSecurity"))
                    .xFrameOptions((Boolean) data.get("xFrameOptions"))
                    .xContentTypeOptions((Boolean) data.get("xContentTypeOptions"))
                    .referrerPolicy((Boolean) data.get("referrerPolicy"))
                    .permissionsPolicy((Boolean) data.get("permissionsPolicy"))

                    // Score
                    .overallScore((Integer) data.get("overallScore"))
                    .grade((String) data.get("grade"))

                    .build();

            scanResultRepository.save(result);

            savedScan.markCompleted();

        } catch (Exception e) {

            savedScan.markFailed(e.getMessage());

        }

        return scanRepository.save(savedScan);
    }

    @Override
    public Scan getScanById(Long id) {
        return scanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Scan not found"));
    }

    @Override
    public List<Scan> getScansByProject(Long projectId) {
        return scanRepository.findByProjectId(projectId);
    }

    @Override
    public List<Scan> getAllScans() {
        return scanRepository.findAll();
    }
}