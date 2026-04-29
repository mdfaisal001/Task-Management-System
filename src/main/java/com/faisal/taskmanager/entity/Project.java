package com.faisal.taskmanager.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Many projects can be created by one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User createdBy;
}