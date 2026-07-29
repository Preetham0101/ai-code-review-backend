package com.preetham.aicodereview.controller;

import com.preetham.aicodereview.dto.ProjectRequest;
import com.preetham.aicodereview.dto.ProjectResponse;
import com.preetham.aicodereview.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    /**
     * Create Project
     */
    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(
            @Valid @RequestBody ProjectRequest request,
            Principal principal) {

        return ResponseEntity.ok(
                projectService.createProject(request, principal)
        );
    }

    /**
     * Get All Projects of Logged-in User
     */
    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getProjects(
            Principal principal) {

        return ResponseEntity.ok(
                projectService.getMyProjects(principal)
        );
    }

    /**
     * Get Single Project
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProject(
            @PathVariable Long id,
            Principal principal) {

        return ResponseEntity.ok(
                projectService.getProject(id, principal)
        );
    }

}