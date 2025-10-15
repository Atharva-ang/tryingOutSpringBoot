# TaskForge API

A robust and secure RESTful API for a task management application, built with Java and the Spring Boot framework. This project serves as a comprehensive backend service for a Trello-like application, featuring user authentication, task management, and a clean, layered architecture.

# Features

**User Authentication:** Secure user registration and login endpoints using Spring Security.
**Authorization:** Users can only view and manage their own tasks.
**CRUD Operations:** Full Create, Read, Update, and Delete functionality for tasks.
**API Documentation:** Interactive API documentation generated with Swagger/OpenAPI.
**Containerization:** Fully containerized with Docker for easy deployment and scalability.

# Technologies Used

**Backend:** Java 17 (or 21), Spring Boot 3
**Security:** Spring Security
**Data:** Spring Data JPA, H2 Database
**Testing:** JUnit 5, Mockito
**Documentation:** SpringDoc (Swagger UI)
**Build & Deployment:** Maven, Docker

# Getting Started

# Prerequisites
* JDK 17 (or 21)
* Maven 3.8+
* Docker Desktop (optional)

# Running the Application

1.  **Clone the repository:**
    ```bash
    git clone [Your-GitHub-Repo-URL]
    ```
2.  **Navigate to the project directory:**
    ```bash
    cd task-forge
    ```
3.  **Build the project using Maven:**
    ```bash
    mvn clean install
    ```
4.  **Run the application:**
    ```bash
    java -jar target/task-forge-0.0.1-SNAPSHOT.jar
    ```
The application will start on `http://localhost:8080`.

## API Documentation

Once the application is running, the interactive API documentation can be accessed at:

`http://localhost:8080/swagger-ui/index.html`