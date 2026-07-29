package com.preetham.aicodereview.service;

import com.preetham.aicodereview.dto.ProjectRequest;
import com.preetham.aicodereview.dto.ProjectResponse;

import java.security.Principal;
import java.util.List;

public interface ProjectService {

    /**
     * Create Project
     */
    ProjectResponse createProject(
            ProjectRequest request,
            Principal principal
    );

    /**
     * Get All Projects
     */
    List<ProjectResponse> getMyProjects(
            Principal principal
    );

    /**
     * Get Single Project
     */
    ProjectResponse getProject(
            Long id,
            Principal principal
    );

}