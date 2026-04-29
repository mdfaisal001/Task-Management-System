package com.faisal.taskmanager.service;

import com.faisal.taskmanager.dto.TaskRequestDTO;
import com.faisal.taskmanager.dto.TaskResponseDTO;
import com.faisal.taskmanager.entity.Project;
import com.faisal.taskmanager.entity.Task;
import com.faisal.taskmanager.entity.TaskStatus;
import com.faisal.taskmanager.entity.User;
import com.faisal.taskmanager.repository.ProjectRepository;
import com.faisal.taskmanager.repository.TaskRepository;
import com.faisal.taskmanager.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository,
                       ProjectRepository projectRepository,
                       UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    //  CREATE
    public TaskResponseDTO createTask(TaskRequestDTO dto) {

        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setProject(project);
        task.setAssignedUser(user);

        Task saved = taskRepository.save(task);

        return mapToDTO(saved);
    }

    //  GET ALL
    public List<TaskResponseDTO> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // BY PROJECT
    public List<TaskResponseDTO> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    //  BY USER
    public List<TaskResponseDTO> getTasksByUser(Long userId) {
        return taskRepository.findByAssignedUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // BY STATUS
    public List<TaskResponseDTO> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // UPDATE
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());

        Task updated = taskRepository.save(task);

        return mapToDTO(updated);
    }

    // DELETE
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        taskRepository.delete(task);
    }

    // MAPPING
    private TaskResponseDTO mapToDTO(Task task) {
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setProjectName(task.getProject().getName());
        dto.setUserName(task.getAssignedUser().getName());
        return dto;
    }
}
















/*package com.faisal.taskmanager.service;

import com.faisal.taskmanager.entity.Task;
import com.faisal.taskmanager.entity.TaskStatus;
import com.faisal.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
  //GET TASK BY project
    public List<Task> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    // get task by user
    public List<Task> getTasksByUser(Long projectId){
        return taskRepository.findByAssignedUserId(projectId);
    }

    //get task by status

    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    //update the tasks;
    public Task updateTask(Long id, Task updatedTask) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());

        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        taskRepository.delete(task);
    }
}*/