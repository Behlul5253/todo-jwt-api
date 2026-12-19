# Todo JWT API

Spring Boot REST API with BCrypt password hashing, JJWT (`0.12.6`) stateless authentication, MySQL persistence, and protected Todo CRUD endpoints (`/api/todos`).

## Endpoints
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/todos` (Bearer JWT)
- `POST /api/todos` (Bearer JWT)
- `PUT /api/todos/{id}` (Bearer JWT)
- `DELETE /api/todos/{id}` (Bearer JWT)