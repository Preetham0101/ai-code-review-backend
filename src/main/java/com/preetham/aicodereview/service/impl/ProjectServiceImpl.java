package com.preetham.aicodereview.service.impl;

import com.preetham.aicodereview.dto.ProjectRequest;
import com.preetham.aicodereview.dto.ProjectResponse;
import com.preetham.aicodereview.entity.Project;
import com.preetham.aicodereview.entity.User;
import com.preetham.aicodereview.repository.ProjectRepository;
import com.preetham.aicodereview.repository.UserRepository;
import com.preetham.aicodereview.service.ProjectService;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository,
                              UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    /**
     * Create Project
     */
    @Override
    public ProjectResponse createProject(ProjectRequest request,
                                         Principal principal) {

        if (principal == null) {
            throw new RuntimeException("Unauthorized");
        }

        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Project project = Project.builder()
                .projectName(request.getProjectName())
                .description(request.getDescription())
                .sourceCode(request.getSourceCode())
                .createdAt(LocalDateTime.now())
                .user(user)
                .build();

        Project savedProject = projectRepository.save(project);

        return mapToResponse(savedProject);
    }

    /**
     * Get All Projects
     */
    @Override
    public List<ProjectResponse> getMyProjects(Principal principal) {

        if (principal == null) {
            throw new RuntimeException("Unauthorized");
        }

        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return projectRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Get Single Project
     */
    @Override
    public ProjectResponse getProject(Long id,
                                      Principal principal) {

        if (principal == null) {
            throw new RuntimeException("Unauthorized");
        }

        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Project project = projectRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new RuntimeException("Project not found"));

        return mapToResponse(project);
    }

    /**
     * Convert Entity to DTO
     */
    private ProjectResponse mapToResponse(Project project) {

        return new ProjectResponse(
                project.getId(),
                project.getProjectName(),
                project.getDescription(),
                project.getSourceCode()
        );
    }
}