# Auth Service

## Responsibility
The Auth Service handles **user authentication and identity management**.

## Features
- User registration
- User login
- JWT token issuing
- User identity lookup via gateway-provided header

## Endpoints

| Method | Endpoint |
|------|---------|
| POST | `/auth/register` |
| POST | `/auth/login` |
| GET | `/auth/me` |
| GET | `/auth/ping` |

## Security
- Does NOT validate JWT tokens
- Trusts the Gateway for authentication
- Uses `X-User` header for identity

## Database
- PostgreSQL
- Owns user credentials and password hashes
- Passwords are stored using BCrypt hashing

## Notes
- Stateless authentication using JWT
- JWT issuer: `mini-lms-auth`
- Token expiration: 1 hour
