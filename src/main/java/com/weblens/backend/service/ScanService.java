package com.weblens.backend.service;

import com.weblens.backend.entity.Scan;

import java.util.List;

public interface ScanService {

    Scan startScan(Scan scan);

    Scan getScanById(Long id);

    List<Scan> getScansByProject(Long projectId);

    List<Scan> getAllScans();
}