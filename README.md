# Enterprise Employee Management System

Independent full-stack portfolio project for managing an employee directory and departments.

**Status:** Initial implementation. Build and runtime verification pending. Not a production HR system.

## Features
- Employee and department CRUD, search, department filter, pagination and counts.
- JWT login with administrator and read-only viewer roles.
- Angular 20 interface with Angular Material buttons, Spring Boot 3.5, Java 21 and MySQL 8.4.
- Service-layer unit tests, Docker Compose and GitHub Actions build workflow.

## Architecture
```mermaid
flowchart LR
  A[Angular UI] -->|HTTP JSON / JWT| B[Spring Security]
  B --> C[REST controllers]
  C --> D[Employee service]
  D --> E[Spring Data JPA]
  C --> E
  E --> F[(MySQL)]
```

## Run with Docker (recommended)
Install Docker Desktop and start it. In the project root:
```bash
cp .env.example .env
```
Open `.env` in your editor. Set unique strong passwords for all four password variables and a random JWT secret (at least 32 bytes; generate with `openssl rand -hex 32`). Never commit `.env`.
```bash
docker compose up --build
```
Open http://localhost:4200. Sign in as `admin` using ADMIN_PASSWORD. Add a department, then add an employee using fictional data. Sign in as `viewer` with VIEWER_PASSWORD to verify read-only access. Swagger UI: http://localhost:8080/swagger-ui/index.html. For authenticated API calls use the token from POST /api/auth/login as an Authorization: Bearer header (for example in Postman).

Stop containers with `docker compose down`. The database volume persists.

## Run locally with IntelliJ and Homebrew MySQL
Start MySQL and log in as root using `mysql -u root -p`. Run the following, replacing the placeholder with your own strong password:
```sql
CREATE DATABASE IF NOT EXISTS employee_management;
CREATE USER IF NOT EXISTS 'employee_app'@'localhost' IDENTIFIED BY 'REPLACE_WITH_STRONG_PASSWORD';
GRANT ALL PRIVILEGES ON employee_management.* TO 'employee_app'@'localhost';
```
Open `backend/pom.xml` as a Maven project in IntelliJ. Select JDK 21. Set DB_PASSWORD, ADMIN_PASSWORD, VIEWER_PASSWORD and JWT_SECRET in the Application run configuration environment variables. Run Application.java. Install Node.js 22.12+ and run in a separate terminal:
```bash
cd frontend
npm install
npm start
```
Open http://localhost:4200. The Angular development proxy forwards API requests.

## API overview
| Method | Path | Access |
|---|---|---|
| POST | /api/auth/login | Public |
| GET | /api/employees?q=&department=&page=0&size=10 | Admin, viewer |
| GET | /api/employees/{id} | Admin, viewer |
| POST | /api/employees | Admin |
| PUT / DELETE | /api/employees/{id} | Admin |
| GET | /api/departments | Admin, viewer |
| POST | /api/departments | Admin |
| PUT / DELETE | /api/departments/{id} | Admin |
| GET | /api/stats | Admin, viewer |

Employee JSON: `{"name":"Alex Morgan","email":"alex@example.com","title":"Engineer","departmentId":1}` (use an existing department ID).

## Verification checklist
- [ ] Backend Maven tests pass (`mvn -f backend/pom.xml verify`, or IntelliJ Maven panel).
- [ ] Angular build passes (`npm run build` in frontend).
- [ ] Admin creates, edits, searches and deletes employees and departments.
- [ ] Viewer can read but receives HTTP 403 on write requests.
- [ ] Invalid credentials return 401; duplicate email returns 409.
- [ ] Data persists after restart.
- [ ] Add actual screenshots after running the UI.

## Scope and tradeoffs
Demo users are in memory and passwords come from environment variables; employee records persist in MySQL. Tokens are held in browser memory and expire after one hour. Hibernate schema update is for local development. Production improvements include database migrations, persistent user management, TLS, rate limiting, audit logs, refresh-token strategy and integration/browser tests. No production deployment or performance claims are made. Dependencies use version ranges in the frontend; generate and commit a lockfile after the first successful install.

## Author
Bidhya Sagar Paudel | [GitHub](https://github.com/bidhyasagar7)
