package com.weblens.backend.repository;

import com.weblens.backend.entity.Scan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScanRepository extends JpaRepository<Scan, Long> {

    List<Scan> findByProjectId(Long projectId);

    List<Scan> findByStatus(String status);
}