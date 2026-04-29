package com.faisal.taskmanager.repository;

import com.faisal.taskmanager.entity.Task;
import com.faisal.taskmanager.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByProjectId(Long projectId);
    List<Task> findByAssignedUserId(Long userId);
    List<Task> findByStatus(TaskStatus status);
}