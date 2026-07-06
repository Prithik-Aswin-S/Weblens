package com.weblens.backend.service;

import com.weblens.backend.entity.Project;

import java.util.List;

public interface ProjectService {

    Project createProject(Project project);

    List<Project> getProjectsByUser(Long userId);

    Project getProjectById(Long id);

    void deleteProject(Long id);
}