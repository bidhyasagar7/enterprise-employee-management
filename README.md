# Enterprise Employee Management System

A full-stack enterprise employee management application built with Java 21, Spring Boot 3.5, Angular 20 and MySQL 8.4. The application demonstrates REST API development, role-based authentication, database integration and containerized application deployment.

**Status:** Implemented, successfully built, functionally tested using Docker Compose and published on GitHub.

## Technology Stack

| Category | Technologies |
|---|---|
| Backend | Java 21, Spring Boot 3.5 |
| Frontend | Angular 20, TypeScript, Angular Material |
| Database | MySQL 8.4 |
| Security | Spring Security, JWT |
| ORM | Spring Data JPA, Hibernate |
| API Documentation | Swagger, OpenAPI |
| Testing | JUnit, Mockito |
| DevOps | Docker, Docker Compose, GitHub Actions |
| Build Tools | Maven, npm |
| Version Control | Git, GitHub |

## Features

- Employee and department management.
- Create, read, update and delete operations.
- Employee search, department filtering and pagination.
- Dashboard with employee and department counts.
- JWT-based authentication.
- Administrator and read-only viewer roles.
- Role-based access control.
- RESTful API architecture.
- Database persistence using MySQL.
- Interactive API documentation using Swagger.
- Service-layer unit tests.
- Containerized application deployment.
- Automated CI workflow using GitHub Actions.

## Architecture

```mermaid
flowchart LR
    A[Angular UI] -->|HTTP JSON / JWT| B[Spring Security]
    B --> C[REST Controllers]
    C --> D[Employee Service]
    D --> E[Spring Data JPA]
    C --> E
    E --> F[(MySQL)]
```

## Run with Docker (Recommended)

### Prerequisites

- Docker Desktop
- Docker Compose
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/bidhyasagar7/enterprise-employee-management.git
cd enterprise-employee-management
```

### 2. Configure Environment Variables

```bash
cp .env.example .env
```

Open `.env` and configure strong, unique passwords for the following variables:

- DB_PASSWORD
- DB_ROOT_PASSWORD
- ADMIN_PASSWORD
- VIEWER_PASSWORD
- JWT_SECRET

Generate a secure JWT secret using:

```bash
openssl rand -hex 32
```

Never commit the `.env` file to version control.

### 3. Build and Start the Application

```bash
docker compose up --build -d
```

Verify container status:

```bash
docker compose ps
```

### 4. Access the Application

| Service | URL |
|---|---|
| Angular Frontend | http://localhost:4200 |
| Spring Boot Backend | http://localhost:8080 |
| Swagger UI | http://localhost:8080/swagger-ui/index.html |

### 5. Authentication

| Username | Password | Role |
|---|---|---|
| admin | ADMIN_PASSWORD | Administrator |
| viewer | VIEWER_PASSWORD | Read-only viewer |

Passwords are configured through environment variables.

For authenticated API requests, obtain a JWT token from `POST /api/auth/login` and include it in the Authorization header.

```text
Authorization: Bearer YOUR_JWT_TOKEN
```

### 6. Stop the Application

```bash
docker compose down
```

The database volume persists after stopping the containers.

## Run Locally with IntelliJ and Homebrew MySQL

### Prerequisites

- Java 21
- IntelliJ IDEA
- Maven
- MySQL 8.4
- Node.js 22.12+
- npm

Start MySQL and connect as root:

```bash
mysql -u root -p
```

Create the application database and user:

```sql
CREATE DATABASE IF NOT EXISTS employee_management;

CREATE USER IF NOT EXISTS 'employee_app'@'localhost'
IDENTIFIED BY 'REPLACE_WITH_STRONG_PASSWORD';

GRANT ALL PRIVILEGES ON employee_management.*
TO 'employee_app'@'localhost';
```

Open `backend/pom.xml` as a Maven project in IntelliJ.

Select JDK 21 and configure the following environment variables in the application run configuration:

- DB_PASSWORD
- ADMIN_PASSWORD
- VIEWER_PASSWORD
- JWT_SECRET

Run `Application.java`.

Start the Angular frontend in a separate terminal:

```bash
cd frontend
npm install
npm start
```

Open http://localhost:4200.

The Angular development proxy forwards API requests to the backend.

## REST API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/login` | Public |
| GET | `/api/employees?q=&department=&page=0&size=10` | Admin, Viewer |
| GET | `/api/employees/{id}` | Admin, Viewer |
| POST | `/api/employees` | Admin |
| PUT | `/api/employees/{id}` | Admin |
| DELETE | `/api/employees/{id}` | Admin |
| GET | `/api/departments` | Admin, Viewer |
| POST | `/api/departments` | Admin |
| PUT | `/api/departments/{id}` | Admin |
| DELETE | `/api/departments/{id}` | Admin |
| GET | `/api/stats` | Admin, Viewer |

### Sample Employee Request

```json
{
  "name": "Alex Morgan",
  "email": "alex@example.com",
  "title": "Software Engineer",
  "departmentId": 1
}
```

Use an existing department ID when creating an employee.

## Testing

Run backend tests:

```bash
mvn -f backend/pom.xml verify
```

Build the frontend:

```bash
cd frontend
npm install
npm run build
```

## Continuous Integration

The repository includes a GitHub Actions CI workflow located at:

```text
.github/workflows/ci.yml
```

The workflow provides automated build verification for the application.

## Verification Checklist

- [x] Docker Compose build completed successfully.
- [x] Spring Boot backend running successfully.
- [x] Angular frontend built successfully.
- [x] MySQL database connectivity verified.
- [x] Administrator login verified.
- [x] Dashboard functionality verified.
- [x] Department creation verified.
- [x] Employee creation verified.
- [x] Employee editing verified.
- [x] Employee deletion verified.
- [x] Employee search and filtering verified.
- [x] Swagger UI accessible.
- [x] Logout functionality verified.
- [x] Source code published on GitHub.
- [ ] Backend Maven test suite independently verified.
- [ ] GitHub Actions CI results verified.
- [ ] Viewer authorization and API error responses verified.
- [ ] Database persistence after restart verified.

## Security

- JWT-based authentication.
- Role-based authorization.
- Environment-based credential configuration.
- Administrator and viewer access separation.
- JWT expiration after one hour.
- Sensitive environment files excluded from version control.

## Future Enhancements

- Persistent user management.
- Database migrations using Flyway or Liquibase.
- Refresh token implementation.
- Audit logging.
- API rate limiting.
- Integration and end-to-end testing.
- Frontend dependency lockfile.
- Cloud deployment using AWS.
- Application monitoring and observability.

## Project Scope

This is an independent software engineering portfolio project designed to demonstrate enterprise full-stack development practices.

The application uses in-memory demo users, environment-based credentials and persistent employee records in MySQL. Hibernate schema updates are intended for local development.

The application is not intended for production HR operations. No production deployment or performance claims are made.

## Author

**Bidhya Sagar Paudel**

Full Stack Java Developer

- GitHub: https://github.com/bidhyasagar7
- LinkedIn: https://www.linkedin.com/in/bidhyasagarpaudel/
