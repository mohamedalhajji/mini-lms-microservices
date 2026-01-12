# Mini LMS – Microservices Backend

This project is a Mini Learning Management System (LMS) implemented using a microservices architecture.  
It was developed as a university project to demonstrate backend design, service decomposition, gateway-level security, and containerized deployment.

The backend is feature-complete and finalized. No further logic changes are intended.

---

## Architecture Overview

The system follows a **gateway-centric microservices architecture**:

- Spring Cloud Gateway acts as the single public entry point
- Authentication is handled once at the gateway
- Internal services trust the gateway and do not re-validate JWTs
- Each service owns its own database (database-per-service pattern)

---

## Services

| Service | Responsibility | Port |
|-------|---------------|------|
| Gateway | Routing, JWT validation, security boundary | 8080 |
| Auth Service | User registration, login, JWT issuing | 8081 (internal) |
| Course Service | Course listing and retrieval | 8082 (internal) |
| Enrollment Service | Course enrollments per user | 8083 (internal) |

Only port **8080** is exposed to the host.

---

## Security Model (Intentional Design)

This project intentionally applies authentication at the **API Gateway only**.

### Authentication Flow

1. User authenticates via `/auth/login`
2. Gateway validates the JWT (HS256)
3. Gateway extracts the JWT subject and injects the header:
   ```
   X-User: <username>
   ```
4. Downstream services:
   - trust the gateway
   - use `X-User` as the user identity
   - do not parse or validate JWTs

This avoids duplicated security logic and matches standard gateway patterns taught in class.

---

## Technology Stack

- Java 17
- Spring Boot 3
- Spring Security 6
- Spring Cloud Gateway (Reactive)
- JWT (HS256)
- PostgreSQL 16
- Docker & Docker Compose

---

## Running the Project

### Prerequisites
- Docker
- Docker Compose

### Start all services

```bash
docker compose up --build
```

After startup:
- Gateway: http://localhost:8080
- Internal services are not directly accessible

---

## API Overview

### Public Endpoints

| Method | Endpoint | Description |
|------|---------|------------|
| POST | `/auth/register` | Create a new user |
| POST | `/auth/login` | Login and receive JWT |
| GET | `/auth/ping` | Auth service health check |
| GET | `/actuator/health` | Gateway health check |

### Protected Endpoints (JWT required)

| Method | Endpoint | Description |
|------|---------|------------|
| GET | `/courses` | List all courses |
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
- Users can only see their own enrollments

---

## Observability

All services expose:

```
/actuator/health
```

These endpoints are publicly accessible for monitoring and screenshots.

---

## API Documentation (Swagger / OpenAPI)

Swagger is enabled per service but **not routed through the gateway**.

Reason:
- Prevent exposing internal APIs publicly
- Acceptable for a university project

Swagger UIs can be accessed internally for documentation screenshots.

---

## Documentation Assets

Architecture diagrams and API flow screenshots are stored in the `docs/` directory.

### Architecture Diagrams

#### System Context (C4)
![C4 Context Diagram](docs/diagrams/c4-context.png)

#### Container Diagram (C4)
![C4 Container Diagram](docs/diagrams/c4-container.png)

#### Component Diagram – Enrollment Service
![C4 Component Diagram](docs/diagrams/c4-component-enrollment.png)

---

## API Flow Screenshots

The following screenshots demonstrate correct system behavior and validation logic:

- `docker-compose-up.png` – All services running successfully
- `actuator-health.png` – Gateway health check
- `auth-register-201.png` – User registration success
- `auth-login-200.png` – Login and JWT issuance
- `courses-401.png` – Unauthorized access without JWT
- `courses-200.png` – Authorized course listing
- `enroll-201.png` – Successful course enrollment
- `enroll-409.png` – Duplicate enrollment blocked
- `enrollments-me-200.png` – User enrollment listing
- `enroll-invalid-course-400.png` – Invalid course validation

---

## Notes

- The system is designed for clarity and correctness rather than production hardening
- Service-to-service calls use REST over Docker network
- No service discovery is used by design
