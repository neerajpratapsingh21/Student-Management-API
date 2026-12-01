# Student Management REST API

A backend REST API built with **Java and Spring Boot** to create, retrieve, update, soft-delete, and restore student records.

## Overview
The project demonstrates CRUD operations and record-management functionality using a layered backend architecture. DTOs are used for request/response handling, while JPA entities are used for database mapping.

## Key Features
- Create student records.
- Retrieve all active student records.
- Retrieve a student by ID.
- Retrieve a student by roll number.
- Retrieve a student by name.
- Full update using PUT.
- Partial update using PATCH.
- Soft delete by updating a status flag.
- Restore a soft-deleted student.
- Exception handling.

## Technology Stack
- Java
- Spring Boot and Spring MVC
- Spring Data JPA
- Hibernate
- SQL / relational database (write the exact database name configured in your project)
- Postman for API testing

## Architecture
- **Controller Layer** – exposes REST endpoints and handles requests.
- **Service Layer** – contains student-management logic.
- **Repository Layer** – performs database operations using Spring Data JPA.
- **Entity Layer** – maps Java objects to database records.
- **DTOs** – transfer request and response data.

```text
Postman / API Client
        |
    Controller
        |
     Service
        |
   Repository
        |
    Database
```

## API Operations
The following table describes the operations. Make sure the paths match your actual controller mappings.

| Operation | Method | Purpose |
|---|---|---|
| Create student | POST | Adds a student record |
| Get all students | GET | Retrieves the student list |
| Get by ID | GET | Retrieves a student by ID |
| Get by roll number | GET | Retrieves a student by roll number |
| Get by name | GET | Retrieves a student by name |
| Full update | PUT | Replaces the existing student data |
| Partial update | PATCH | Updates only supplied fields |
| Soft delete | PATCH | Changes the student's deletion-status flag |
| Restore | PATCH | Changes the flag back to active |

## PUT vs PATCH
- **PUT:** Performs a full update. In this implementation, omitted fields may become `null` when the submitted object replaces the existing data.
- **PATCH:** Updates only the specified fields and keeps other existing values unchanged.

## Soft Delete and Restore
The delete operation is a **soft delete**. Instead of permanently removing the database row, the application changes a status flag to mark the student as deleted. Normal retrieval operations should return active records only. Restore changes the flag back to the active state.

## Example Endpoint Patterns
These are illustrative patterns, not confirmed routes. Replace them with the exact mappings from your controllers.

```http
POST   /api/students
GET    /api/students
GET    /api/students/{id}
GET    /api/students?rollNumber={rollNumber}
GET    /api/students?name={name}
PUT    /api/students/{id}
PATCH  /api/students/{id}
PATCH  /api/students/{id}/delete
PATCH  /api/students/{id}/restore
```

## How to Run
1. Clone the repository.
2. Open the project in your Java IDE.
3. Configure the database connection in `application.properties`.
4. Ensure the database service is running.
5. Run the Spring Boot main application class.

If the project uses Maven and has a `pom.xml`:

```bash
mvn spring-boot:run
```

## Testing with Postman
Suggested test sequence:
1. Create a student using POST.
2. Retrieve the student by ID, roll number, and name.
3. Retrieve all students.
4. Test full update using PUT.
5. Test partial update using PATCH.
6. Soft-delete the student and verify it is excluded from normal retrieval.
7. Restore the student and verify it is available again.

## What I Learned
- Designing REST APIs with Spring Boot.
- Implementing CRUD operations.
- Understanding PUT vs PATCH.
- Implementing soft delete and restore.
- Using DTOs and JPA entities.
- Applying Controller-Service-Repository architecture.
- Testing APIs with Postman.

## Author
**Neeraj Pratap Singh**

