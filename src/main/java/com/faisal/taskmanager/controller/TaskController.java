
package com.faisal.taskmanager.controller;

import com.faisal.taskmanager.dto.TaskRequestDTO;
import com.faisal.taskmanager.dto.TaskResponseDTO;
import com.faisal.taskmanager.entity.TaskStatus;
import com.faisal.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    //CREATE
    @PostMapping
    public TaskResponseDTO createTask(@Valid  @RequestBody TaskRequestDTO dto) {
        return taskService.createTask(dto);
    }

    //  GET ALL
    @GetMapping
    public List<TaskResponseDTO> getTasks() {
        return taskService.getAllTasks();
    }

    //BY PROJECT
    @GetMapping("/project/{projectId}")
    public List<TaskResponseDTO> getTasksByProject(@PathVariable Long projectId) {
        return taskService.getTasksByProject(projectId);
    }

    //BY USER
    @GetMapping("/user/{userId}")
    public List<TaskResponseDTO> getTasksByUser(@PathVariable Long userId) {
        return taskService.getTasksByUser(userId);
    }

    //BySTATUS
    @GetMapping("/status/{status}")
    public List<TaskResponseDTO> getTasksByStatus(@PathVariable TaskStatus status) {
        return taskService.getTasksByStatus(status);
    }

    //UPDATE
    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable Long id,@Valid @RequestBody TaskRequestDTO dto) {
        return taskService.updateTask(id, dto);
    }

    //DELETE
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}





/*package com.faisal.taskmanager.controller;

import com.faisal.taskmanager.entity.Task;
import com.faisal.taskmanager.entity.TaskStatus;
import com.faisal.taskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @GetMapping
    public List<Task> getTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/project/{projectId}")

    public List<Task> getTasksByProject(@PathVariable Long projectId){
        return taskService.getTasksByProject(projectId);
    }

    @GetMapping("/user/{userId}")

    public List<Task> getTasksByUser(@PathVariable Long userId){
        return taskService.getTasksByUser(userId);
    }

    @GetMapping("/status/{status}")
    public List<Task> getTasksByStatus(@PathVariable TaskStatus status) {
        return taskService.getTasksByStatus(status);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
         taskService.deleteTask(id);
    }

} */