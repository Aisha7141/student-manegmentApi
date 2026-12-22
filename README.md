# Student Management API

A REST API built with **Java and Spring Boot** for managing students, calculating grades from marks and producing course reports.

> **Pair project** for Assignment 3 (Building an HTTP Web API Service) in DATA2410 at OsloMet, spring 2026.
> The course offered a C# starter project; we chose to build the API from scratch in Java with Spring Boot instead.

## Features

- Full CRUD for students (name, course, marks) with proper status codes (`404 Not Found`, `204 No Content`)
- Calculate grades for all students from their marks and save them to the database
- Generate a per-course report with the number of students, average marks and grade distribution

## Tech stack

- Java 17
- Spring Boot (Spring Web, Spring Data JPA)
- H2 in-memory database
- Maven

## Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/Students` | List all students |
| `GET` | `/api/Students/{id}` | Get one student, or `404` if not found |
| `POST` | `/api/Students` | Create a student |
| `PUT` | `/api/Students/{id}` | Update a student's name, course and marks (`204`, or `404`) |
| `DELETE` | `/api/Students/{id}` | Delete a student (`204`, or `404`) |
| `POST` | `/api/Students/calculate-grades` | Calculate and save grades for all students |
| `GET` | `/api/Students/report` | Course report: total students, average marks and grade distribution |
| `GET` | `/health` | Checks that the API can reach the database |

### Grading scale

| Marks | Grade |
|---|---|
| 90–100 | A |
| 80–89 | B |
| 70–79 | C |
| below 70 | D |

### Example

```http
POST /api/Students
Content-Type: application/json

{
  "name": "Jane Smith",
  "course": "DATA2410",
  "marks": 92
}
```

Example response from `GET /api/Students/report`:

```json
[
  {
    "courseName": "DATA2410",
    "totalStudents": 2,
    "averageMarks": 88.5,
    "gradeDistribution": { "A": 1, "B": 1, "C": 0, "D": 0 }
  }
]
```

## Running the project

Requires Java 17 or newer.

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API runs on `http://localhost:8080`. You can send the example requests in `test1.http` directly from IntelliJ or VS Code.

The H2 console is available at `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:studentsdb`, user `sa`, no password). The database is in memory, so data is reset when the application restarts.

## Project structure

```
src/main/java/.../
├── Student.java              JPA entity
├── StudentRepository.java    Spring Data JPA repository
├── StudentController.java    REST endpoints, grade calculation and report
└── HealthController.java     Database health check
```

## Team

Built by two students as a pair assignment.
