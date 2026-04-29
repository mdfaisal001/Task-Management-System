package com.faisal.taskmanager.service;

import com.faisal.taskmanager.dto.ProjectRequestDTO;
import com.faisal.taskmanager.dto.ProjectResponseDTO;
import com.faisal.taskmanager.entity.Project;
import com.faisal.taskmanager.entity.User;
import com.faisal.taskmanager.repository.ProjectRepository;
import com.faisal.taskmanager.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository,
                          UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    //Create Project using DTO
    public ProjectResponseDTO createProject(ProjectRequestDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Project project = new Project();
        project.setName(dto.getName());
        project.setCreatedBy(user);

        Project saved = projectRepository.save(project);

        return mapToDTO(saved);
    }

    //Get all projects (DTO)
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    //Get projects by user (DTO)
    public List<ProjectResponseDTO> getProjectsByUser(Long userId) {
        return projectRepository.findByCreatedById(userId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    //  Mapping method
    private ProjectResponseDTO mapToDTO(Project project) {
        ProjectResponseDTO dto = new ProjectResponseDTO();
        dto.setId(project.getId());
        dto.setName(project.getName());
        dto.setUserName(project.getCreatedBy().getName());
        return dto;
    }
}













/*package com.faisal.taskmanager.service;

import com.faisal.taskmanager.entity.Project;
import com.faisal.taskmanager.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public List<Project> getProjectsByUser(Long userId) {
        return projectRepository.findByCreatedById(userId);
    }
} */