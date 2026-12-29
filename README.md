# Student Management System (Spring Boot + Java 21 + PostgreSQL)

Backend REST API for user registration, email/password JWT login, and student CRUD operations.

## Tech Stack
- **Java 21**
- **Spring Boot 3.4.3** (Web, Data JPA, Security, Validation)
- **MySQL** (`com.mysql:mysql-connector-j`)
- **JWT (`jjwt 0.12.6`)** with BCrypt password hashing

## MySQL Setup
1. Ensure MySQL is running on `localhost:3306`.
2. Create the database:
   ```sql
   CREATE DATABASE studentmanagmentt;
   ```
3. Configure credentials via environment variables (or update `src/main/resources/application.properties`):
   - `DB_URL` (default: `jdbc:mysql://localhost:3306/studentmanagmentt?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`)
   - `DB_USERNAME` (default: `root`)
   - `DB_PASSWORD` (default: empty)
   - `JWT_SECRET` (Base64-encoded >= 256-bit secret)
   - `JWT_EXPIRATION_MS` (default: `86400000`)

## Build & Run
```powershell
mvn test
mvn spring-boot:run
```

## REST API Endpoints

### Authentication
- `POST /api/auth/register` — Register with `{ "name", "email", "password" }` (returns JWT)
- `POST /api/auth/login` — Login with `{ "email", "password" }` (returns JWT)
- `GET /api/auth/me` — Get current authenticated user (requires `Authorization: Bearer <token>`)

### Students (requires `Authorization: Bearer <token>`)
- `POST /api/students` — Create a student
- `GET /api/students` — List all students (optional `?course=...` filter)
- `GET /api/students/{id}` — Get student by ID
- `PUT /api/students/{id}` — Update student by ID
- `DELETE /api/students/{id}` — Delete student by ID
