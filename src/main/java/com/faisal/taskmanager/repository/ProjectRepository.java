package com.faisal.taskmanager.repository;

import com.faisal.taskmanager.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByCreatedById(Long userId);
}