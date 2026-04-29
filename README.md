# Task Manager Backend (Spring Boot)

## 📌 Overview
A RESTful backend application for managing users, projects, and tasks.

## ⚙️ Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok

## 🔥 Features
- CRUD operations for Users, Projects, Tasks
- DTO-based architecture
- Input validation
- Global exception handling
- Filtering (by user, project, status)

## 📡 API Endpoints

### Users
- POST /users
- GET /users

### Projects
- POST /projects
- GET /projects
- GET /projects/user/{userId}

### Tasks
- POST /tasks
- GET /tasks
- GET /tasks/user/{userId}
- GET /tasks/project/{projectId}
- GET /tasks/status/{status}
- PUT /tasks/{id}
- DELETE /tasks/{id}

## ▶️ How to Run
1. Configure MySQL in application.properties
2. Run the application
3. Use Postman to test APIs
