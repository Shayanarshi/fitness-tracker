<div align="center">

# Fitness Tracker

**Fitness Tracking & Recommendation Platform**

A containerized REST API for managing fitness activities, user authentication and activity-based recommendations using Java and Spring Boot.

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://hub.docker.com/r/shayanarshi/fitness-tracker)

![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=flat-square&logo=springsecurity&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?style=flat-square&logo=jsonwebtokens)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=flat-square&logo=swagger&logoColor=black)
[![Docker Pulls](https://img.shields.io/docker/pulls/shayanarshi/fitness-tracker?style=flat-square&logo=docker)](https://hub.docker.com/r/shayanarshi/fitness-tracker)

[Overview](#overview) · [Architecture](#architecture) · [API Reference](#api-reference) · [Getting Started](#getting-started) · [Docker](#docker-deployment)

</div>

---

## Overview

Fitness Tracker is a monolithic Spring Boot backend that allows users to register, authenticate, record workouts, retrieve activity history and manage activity-related recommendations. It separates HTTP request handling, business logic and persistence using a layered architecture, with DTO-based API contracts and JWT-based authentication.

The application is packaged as an executable JAR and a Docker image published to Docker Hub. It is intended as a hands-on backend engineering portfolio project.

## Key Features

| Module | Capabilities |
| :--- | :--- |
| Authentication | User registration, login, JWT issuance and BCrypt password hashing |
| Activity tracking | Record workout type, duration, calories burned and additional metrics |
| Recommendations | Store and retrieve activity-related suggestions, improvements and safety guidelines |
| Persistence | Spring Data JPA, Hibernate, UUID identifiers and MySQL entity relationships |
| API design | REST endpoints, DTOs, Bean Validation and centralized validation exception handling |
| Documentation | Interactive Swagger UI and OpenAPI specification |
| Deployment | Executable JAR, Dockerfile, Docker Hub image and environment-based database configuration |

## Architecture

```mermaid
flowchart TD
    A[Client / Postman / Swagger UI] --> B[Spring Security Filter Chain]
    B --> C[REST Controllers]
    C --> D[Service Layer]
    D --> E[Spring Data JPA Repositories]
    E --> F[(MySQL)]
    B --- G[JWT Authentication Filter]
    C --- H[DTOs and Bean Validation]
    C --- I[Exception Handler]
```

| Layer | Responsibility |
| :--- | :--- |
| Controller | Expose REST endpoints and process HTTP requests |
| Service | Implement application and business logic |
| Repository | Access persistent data through Spring Data JPA |
| Model | Represent database entities and relationships |
| DTO | Define API request and response contracts |
| Security | Handle authentication and access-control configuration |

### Data model

```mermaid
erDiagram
    USER ||--o{ ACTIVITY : tracks
    USER ||--o{ RECOMMENDATION : receives
    ACTIVITY ||--o{ RECOMMENDATION : relates_to
```

## Technology Stack

| Area | Technologies |
| :--- | :--- |
| Backend | Java 21, Spring Boot 4.2.0, Spring MVC |
| Authentication | Spring Security, JJWT 0.13.0, BCrypt |
| Database | MySQL, Spring Data JPA, Hibernate |
| API documentation | Springdoc OpenAPI, Swagger UI |
| Build and testing | Maven Wrapper, JUnit, Postman |
| Containerization | Docker, Eclipse Temurin 21 JRE, Docker Hub |
| Development | Lombok, Git, GitHub |

## API Reference

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Register a user |
| `POST` | `/api/auth/login` | Log in and obtain a JWT |
| `POST` | `/api/activities` | Record a fitness activity |
| `GET` | `/api/activities` | Retrieve user activity history |
| `POST` | `/api/recommendation/generate` | Create an activity recommendation record |
| `GET` | `/api/recommendation/activity/{activityId}` | Retrieve recommendations for an activity |
| `GET` | `/api/recommendation/user/{userId}` | Retrieve recommendations for a user |

### Authentication

Use the token returned by the login endpoint for authenticated requests:

```http
Authorization: Bearer <JWT_TOKEN>
```

For activity endpoints requiring the user identifier, supply:

```http
X-User-ID: <USER_ID>
```

### Interactive documentation

| Resource | Local URL |
| :--- | :--- |
| Swagger UI | [localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html) |
| OpenAPI JSON | [localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs) |

## Project Structure

```text
fitness-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/shayan/fitness/
│   │   │   ├── config/           # OpenAPI configuration
│   │   │   ├── controller/       # REST endpoints
│   │   │   ├── dto/              # Request and response objects
│   │   │   ├── exceptions/       # Validation exception handling
│   │   │   ├── model/            # Entities and enums
│   │   │   ├── repository/       # Data access
│   │   │   ├── security/         # JWT and Spring Security
│   │   │   ├── service/          # Business logic
│   │   │   └── FitnessTrackerApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/                     # Spring Boot context test
├── Dockerfile
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Getting Started

### Prerequisites

- Java 21 and Git
- A running MySQL server
- Docker Desktop (for container deployment)
- Maven Wrapper (included in this repository)

### 1. Clone the repository

```bash
git clone https://github.com/Shayanarshi/fitness-tracker.git
cd fitness-tracker
```

### 2. Create the database

```sql
CREATE DATABASE IF NOT EXISTS fitness_tracker;
```

### 3. Configure environment variables

| Variable | Example | Description |
| :--- | :--- | :--- |
| `DB_URL` | `jdbc:mysql://localhost:3306/fitness_tracker` | JDBC connection URL |
| `DB_USERNAME` | `root` | Local database user |
| `DB_PASSWORD` | `YOUR_PASSWORD` | Database password |

**Windows PowerShell**

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/fitness_tracker"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="YOUR_PASSWORD"
```

**Linux / macOS**

```bash
export DB_URL="jdbc:mysql://localhost:3306/fitness_tracker"
export DB_USERNAME="root"
export DB_PASSWORD="YOUR_PASSWORD"
```

Replace the password placeholder locally. For environments beyond local development, use a dedicated database account with limited privileges.

### 4. Build and run

Windows:

```powershell
.\mvnw.cmd clean package
java -jar target/fitness-tracker-0.0.1-SNAPSHOT.jar
```

Linux / macOS:

```bash
chmod +x mvnw
./mvnw clean package
java -jar target/fitness-tracker-0.0.1-SNAPSHOT.jar
```

Visit [Swagger UI](http://localhost:8080/swagger-ui/index.html) after startup.

## Docker Deployment

The application image is available on **[Docker Hub](https://hub.docker.com/r/shayanarshi/fitness-tracker)** under `shayanarshi/fitness-tracker:latest` (Linux AMD64).

### Pull the published image

```bash
docker pull shayanarshi/fitness-tracker:latest
```

### Run the container

With the database already created and `DB_PASSWORD` set in your terminal:

```bash
docker run --rm --name fitness-tracker -p 8080:8080 -e DB_URL=jdbc:mysql://host.docker.internal:3306/fitness_tracker -e DB_USERNAME=root -e DB_PASSWORD shayanarshi/fitness-tracker:latest
```

> The example assumes MySQL runs on the Docker Desktop host. For a native Linux Docker Engine, configure host-gateway access or use a reachable database hostname. Stop any existing application using port 8080 before starting the container.

### Build an image from source

After generating the JAR using Maven:

```bash
docker build -t fitness-tracker:local .
```

The Dockerfile uses the Eclipse Temurin Java 21 JRE base image and exposes port 8080.

### Container commands

```bash
docker ps
docker logs -f fitness-tracker
docker stop fitness-tracker
```

## Testing & Verification

The Spring Boot application context test has passed with MySQL configured. The seven API endpoints have been exercised manually with Postman, and local Docker startup with host MySQL has been verified.

Run the existing automated test with the database environment configured:

```powershell
.\mvnw.cmd test
```

Comprehensive automated unit, integration and authorization tests remain planned.

## Roadmap

- [x] Authentication and JWT integration
- [x] Activity tracking and recommendation management
- [x] MySQL persistence and input validation
- [x] Swagger/OpenAPI documentation
- [x] Maven packaging and Docker containerization
- [x] Docker Hub publication
- [ ] Externalize JWT signing credentials and harden authorization
- [ ] Docker Compose for application and database orchestration
- [ ] Expanded automated tests and CI/CD
- [ ] AWS deployment
- [ ] React frontend
- [ ] AI-assisted recommendation generation

> **Development status:** This is a learning and portfolio application, not a production-ready fitness or security product. Recommendation records currently store supplied suggestions rather than generating them through AI. Security hardening, including ownership checks and credential management, is planned. Use test data only until these issues are resolved.

## Acknowledgements

Developed as a hands-on learning project following Faisal Memon's Spring Boot Fitness Tracker project course.

## Author

**Shayan Arshi** — Java Full Stack Developer

[![GitHub](https://img.shields.io/badge/GitHub-Shayanarshi-181717?style=flat-square&logo=github)](https://github.com/Shayanarshi)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Shayan_Arshi-0077B5?style=flat-square&logo=linkedin)](https://linkedin.com/in/shayanarshi)
[![Docker Hub](https://img.shields.io/badge/Docker_Hub-shayanarshi-2496ED?style=flat-square&logo=docker)](https://hub.docker.com/r/shayanarshi/fitness-tracker)

---

<div align="center">

Built with Java, Spring Boot and Docker.

</div>
