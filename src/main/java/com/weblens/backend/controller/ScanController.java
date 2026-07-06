package com.weblens.backend.controller;

import com.weblens.backend.entity.Scan;
import com.weblens.backend.service.ScanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scans")
@RequiredArgsConstructor
public class ScanController {

    private final ScanService scanService;

    // START SCAN
    @PostMapping("/start")
    public Scan startScan(@RequestBody Scan scan) {
        return scanService.startScan(scan);
    }

    // GET SCAN BY ID
    @GetMapping("/{id}")
    public Scan getScanById(@PathVariable Long id) {
        return scanService.getScanById(id);
    }

    // GET SCANS BY PROJECT
    @GetMapping("/project/{projectId}")
    public List<Scan> getScansByProject(@PathVariable Long projectId) {
        return scanService.getScansByProject(projectId);
    }

    // GET ALL SCANS
    @GetMapping
    public List<Scan> getAllScans() {
        return scanService.getAllScans();
    }
}