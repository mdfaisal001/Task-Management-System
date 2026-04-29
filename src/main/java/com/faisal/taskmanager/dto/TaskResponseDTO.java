package com.faisal.taskmanager.dto;

import com.faisal.taskmanager.entity.TaskStatus;
import lombok.Data;

@Data
public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;

    private String projectName;
    private String userName;
}