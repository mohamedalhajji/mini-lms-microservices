# Mini LMS – Microservices Backend

This project is a Mini Learning Management System (LMS) backend designed using a **microservices architecture**.  
It was developed as a university project with a strong focus on **architecture, service decomposition, and design reasoning**.

The project includes:
- A **working prototype** consisting of core services
- A **target architecture design** consisting of 10 microservices, as required by the project specification

---

## Architecture Overview

The system follows a **gateway-centric microservices architecture**:

- A single API Gateway acts as the public entry point
- Authentication and JWT validation are centralized at the gateway
- Downstream services trust the gateway and do not re-validate tokens
- Each microservice owns its own database (database-per-service pattern)

The implemented prototype represents a subset of the full target architecture.

---

## Target Microservices Architecture

The final architecture consists of **10 distinct microservices**.

### Implemented Services (Prototype)
These services are fully implemented, containerized, and tested:

| Service | Responsibility |
|------|---------------|
| API Gateway | Routing, security boundary, JWT validation |
| Auth Service | User registration, login, JWT issuing |
| Course Service | Course catalog and retrieval |
| Enrollment Service | Course enrollments per user |

### Conceptual Services (Design Only)
The following services are included in the **target design** to demonstrate scalability and proper service decomposition.  
They are not implemented, as implementation is not required by the project specification.

| Service | Responsibility |
|------|---------------|
| User Profile Service | User profile data and preferences |
| Content Service | Course materials, lessons, and modules |
| Assignment Service | Assignments and submission metadata |
| Grading Service | Grades, rubrics, and feedback |
| Notification Service | Email and in-app notifications |
| Reporting Service | Analytics and reporting |

---

## Security Model (Intentional Design)

Security is applied **only at the API Gateway**.

### Authentication Flow
1. User authenticates via `/auth/login`
2. Gateway validates the JWT (HS256)
3. Gateway extracts the user identity and injects:
   ```
   X-User: <username>
   ```
4. Downstream services:
   - trust the gateway
   - use `X-User` for identity
   - do not parse or validate JWTs

This avoids duplicated security logic and clearly defines the system’s security boundary.

---

## Technology Stack

- Java 17
- Spring Boot 3
- Spring Security 6
- Spring Cloud Gateway (Reactive)
- JWT (HS256)
- PostgreSQL
- Docker & Docker Compose

---

## Running the Prototype

### Prerequisites
- Docker
- Docker Compose

### Start all implemented services
```bash
docker compose up --build
```

Only the API Gateway exposes a public port:
- Gateway: http://localhost:8080

Internal services are accessible only within the Docker network.

---

## API Overview (Prototype)

### Public Endpoints

| Method | Endpoint | Description |
|------|---------|------------|
| POST | `/auth/register` | Register a new user |
| POST | `/auth/login` | Login and receive JWT |
| GET | `/auth/ping` | Auth service health check |
| GET | `/actuator/health` | Gateway health check |

### Protected Endpoints (JWT required)

| Method | Endpoint | Description |
|------|---------|------------|
| GET | `/courses` | List courses |
| GET | `/courses/{id}` | Get course by ID |
| POST | `/enrollments` | Enroll in a course |
| GET | `/enrollments/me` | List user enrollments |
| GET | `/auth/me` | Get authenticated user |

---

## Enrollment Rules

- Missing `courseId` → **400 Bad Request**
- Invalid `courseId` → **400 Bad Request**
- Duplicate enrollment → **409 Conflict**
- Successful enrollment → **201 Created**
- Users can only access their own enrollments

---

## Observability

All implemented services expose:
```
/actuator/health
```

These endpoints are used for monitoring and validation.

---

## API Documentation (Swagger / OpenAPI)

Swagger is enabled per service but **not routed through the API Gateway**.

This prevents exposing internal APIs publicly and is acceptable for a university project.

---

## Documentation Assets

All diagrams and screenshots are stored in the `docs/` directory.

### Architecture Diagrams (Target Design)

- C4 Context Diagram  
- C4 Container Diagram  
- C4 Component Diagram – Enrollment Service  
- C4 Component Diagram – Auth Service  
- C4 Component Diagram – Course Service  

### API Flow Screenshots (Prototype)

- Docker Compose startup
- Authentication and JWT issuance
- Authorized and unauthorized access
- Enrollment success and validation errors
- Actuator health checks

---

## Notes

- The implemented services represent a **functional prototype**
- The full architecture reflects a **scalable target system**
- No service discovery or messaging middleware is used unless required conceptually
