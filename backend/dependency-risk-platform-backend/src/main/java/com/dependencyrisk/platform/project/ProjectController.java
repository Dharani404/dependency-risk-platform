package com.dependencyrisk.platform.project;

import java.security.Principal;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // Create project
    @PostMapping
    public ProjectResponse createProject(
            @Valid @RequestBody ProjectRequest request,
            Principal principal) {

        return projectService.createProject(
                request, principal.getName());
    }

    // View all my projects
    @GetMapping
    public List<ProjectResponse> getMyProjects(Principal principal) {

        return projectService.getMyProjects(principal.getName());
    }

    // View one project
    @GetMapping("/{id}")
    public ProjectResponse getProject(
            @PathVariable Long id,
            Principal principal) {

        return projectService.getProject(id, principal.getName());
    }

    // Update project
    @PutMapping("/{id}")
    public ProjectResponse updateProject(
            @PathVariable Long id,
            @Valid @RequestBody ProjectRequest request,
            Principal principal) {

        return projectService.updateProject(
                id, request, principal.getName());
    }

    // Delete project
    @DeleteMapping("/{id}")
    public String deleteProject(
            @PathVariable Long id,
            Principal principal) {

        projectService.deleteProject(id, principal.getName());

        return "Project deleted successfully";
    }
}

