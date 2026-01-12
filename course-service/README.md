# Course Service

## Responsibility
The Course Service manages **course data** available in the system.

## Features
- List all courses
- Retrieve course by ID
- Seed initial course data

## Endpoints

| Method | Endpoint |
|------|---------|
| GET | `/courses` |
| GET | `/courses/{id}` |

## Security
- Does NOT validate JWT tokens
- Requires `X-User` header (provided by gateway)

## Database
- PostgreSQL
- Stores course entities
- Seeded at startup

## Notes
- Contains static example data for demonstration
- No user-specific logic
