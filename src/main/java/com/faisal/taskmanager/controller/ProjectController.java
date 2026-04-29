package com.faisal.taskmanager.controller;

import com.faisal.taskmanager.dto.ProjectRequestDTO;
import com.faisal.taskmanager.dto.ProjectResponseDTO;
import com.faisal.taskmanager.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // Create Project (DTO)
    @PostMapping
    public ProjectResponseDTO createProject(@RequestBody ProjectRequestDTO dto) {
        return projectService.createProject(dto);
    }

    //Get All Projects (DTO)
    @GetMapping
    public List<ProjectResponseDTO> getProjects() {
        return projectService.getAllProjects();
    }

    //Get Projects by User (DTO)
    @GetMapping("/user/{userId}")
    public List<ProjectResponseDTO> getProjectsByUser(@PathVariable Long userId) {
        return projectService.getProjectsByUser(userId);
    }
}








/*package com.faisal.taskmanager.controller;

import com.faisal.taskmanager.entity.Project;
import com.faisal.taskmanager.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public Project createProject(@RequestBody Project project) {
        return projectService.createProject(project);
    }

    @GetMapping
    public List<Project> getProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/user/{userId}")
    public List<Project> getProjectsByUser(@PathVariable Long userId) {
        return projectService.getProjectsByUser(userId);
    }
} */