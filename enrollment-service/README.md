# Enrollment Service

## Responsibility
The Enrollment Service manages **course enrollments per user**.

## Features
- Enroll user in a course
- List enrollments for authenticated user
- Prevent duplicate enrollments

## Endpoints

| Method | Endpoint |
|------|---------|
| POST | `/enrollments` |
| GET | `/enrollments/me` |

## Request Example

```json
{
  "courseId": 1
}
```

## Business Rules
- Missing courseId → 400
- Invalid courseId → 400
- Duplicate enrollment → 409
- Success → 201

## Security
- Trusts gateway authentication
- Uses `X-User` header for identity

## Inter-Service Communication
- Calls Course Service synchronously to validate course existence

## Database
- PostgreSQL
- Unique constraint on `(username, course_id)`

## Notes
- Ensures user isolation
- Core business logic service
