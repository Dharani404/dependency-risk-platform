package com.dependencyrisk.platform.project;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.dependencyrisk.platform.user.User;
import com.dependencyrisk.platform.user.UserRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository,
                          UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    // Find the logged-in user
    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));
    }

    // Create project
    public ProjectResponse createProject(ProjectRequest request,
                                         String email) {

        User user = getUser(email);

        Project project = new Project();
        project.setName(request.getName());
        project.setDescription(request.getDescription());
        project.setUser(user);

        Project savedProject = projectRepository.save(project);

        return convertToResponse(savedProject);
    }

    // View all projects of logged-in user
    public List<ProjectResponse> getMyProjects(String email) {

        User user = getUser(email);

        return projectRepository.findAllByUser(user)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // View one project
    public ProjectResponse getProject(Long id, String email) {

        User user = getUser(email);

        Project project = projectRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found"));

        return convertToResponse(project);
    }

    // Update project
    public ProjectResponse updateProject(Long id,
                                         ProjectRequest request,
                                         String email) {

        User user = getUser(email);

        Project project = projectRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found"));

        project.setName(request.getName());
        project.setDescription(request.getDescription());

        Project updatedProject = projectRepository.save(project);

        return convertToResponse(updatedProject);
    }

    // Delete project
    public void deleteProject(Long id, String email) {

        User user = getUser(email);

        Project project = projectRepository
                .findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found"));

        projectRepository.delete(project);
    }

    // Convert Entity into Response DTO
    private ProjectResponse convertToResponse(Project project) {

        ProjectResponse response = new ProjectResponse();

        response.setId(project.getId());
        response.setName(project.getName());
        response.setDescription(project.getDescription());
        response.setCreatedAt(project.getCreatedAt());

        return response;
    }
}

