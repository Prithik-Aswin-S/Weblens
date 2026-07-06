package com.weblens.backend.service.impl;

import com.weblens.backend.entity.Scan;
import com.weblens.backend.repository.ScanRepository;
import com.weblens.backend.service.ScanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScanServiceImpl implements ScanService {

    private final ScanRepository scanRepository;

    @Override
    public Scan startScan(Scan scan) {
        scan.markRunning();

        // Playwright will be integrated here later

        scan.markCompleted();

        return scanRepository.save(scan);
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