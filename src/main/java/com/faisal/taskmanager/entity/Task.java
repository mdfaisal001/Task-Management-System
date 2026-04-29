package com.faisal.taskmanager.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    // Many tasks belong to one project
    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    // Many tasks assigned to one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User assignedUser;
}