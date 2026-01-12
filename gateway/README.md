# Gateway Service

## Responsibility
The Gateway service is the **single public entry point** to the Mini LMS backend.
It acts as the **security boundary** and routing layer for all downstream services.

## Key Responsibilities
- Route incoming requests to internal services
- Validate JWT tokens (HS256)
- Enforce authentication and authorization rules
- Inject `X-User` header based on JWT subject
- Handle CORS and OPTIONS requests

## Exposed Port
- 8080 (public)

## Security Model
- Validates JWT tokens using a shared secret
- Extracts `sub` (username) from JWT
- Injects:
  ```
  X-User: <username>
  ```
- Downstream services trust this header and do not re-validate JWTs

## Routes

| Path | Destination |
|-----|------------|
| `/auth/**` | auth-service |
| `/courses/**` | course-service |
| `/enrollments/**` | enrollment-service |

## Notes
- This service uses Spring Cloud Gateway (Reactive)
- No business logic is implemented here
- This design avoids duplicated authentication logic
