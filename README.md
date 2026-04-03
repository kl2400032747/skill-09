# Student Exception Handling — Spring Boot Assignment

## Overview
Global Exception Handling using `@ControllerAdvice` with custom exceptions for a university student REST API.

## Project Structure
```
student-exception/
├── pom.xml
└── src/main/java/com/university/studentexception/
    ├── StudentExceptionApplication.java     ← Main class
    ├── controller/
    │   └── StudentController.java           ← REST endpoints
    ├── exception/
    │   ├── StudentNotFoundException.java    ← Custom Exception 1
    │   └── InvalidInputException.java       ← Custom Exception 2
    ├── handler/
    │   └── GlobalExceptionHandler.java      ← @ControllerAdvice
    ├── model/
    │   ├── Student.java                     ← Student model
    │   └── ErrorResponse.java              ← Structured error JSON
    └── service/
        └── StudentService.java             ← Business logic
```

## How to Run

### Prerequisites
- Java 17+
- Maven 3.8+

### Run in Eclipse
1. File → Import → Maven → Existing Maven Projects
2. Browse to `student-exception` folder → Finish
3. Right-click project → Run As → Spring Boot App

### Run in VS Code
```bash
cd student-exception
mvn spring-boot:run
```

### Run in CMD
```bash
cd student-exception
mvn spring-boot:run
```

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/students | Get all students |
| GET | /api/student/{id} | Get student by ID |
| GET | /api/student/search?name=Priya | Search by name |

## Postman Test Cases

### ✅ Valid Request
```
GET http://localhost:8080/api/student/1
```
Response (200 OK):
```json
{
  "id": 1,
  "name": "Aarav Sharma",
  "course": "B.Tech Computer Science",
  "email": "aarav@university.in"
}
```

### ❌ Invalid ID (StudentNotFoundException)
```
GET http://localhost:8080/api/student/99
```
Response (404 Not Found):
```json
{
  "timestamp": "2025-01-01T10:00:00",
  "message": "Student not found with ID: 99",
  "statusCode": 404,
  "error": "Student Not Found",
  "path": "/api/student/99"
}
```

### ❌ Text instead of number (InvalidInputException)
```
GET http://localhost:8080/api/student/abc
```
Response (400 Bad Request):
```json
{
  "timestamp": "2025-01-01T10:00:00",
  "message": "Invalid input: 'abc' is not a valid student ID. Please provide a numeric value.",
  "statusCode": 400,
  "error": "Invalid Input",
  "path": "/api/student/abc"
}
```

### ❌ Negative ID (InvalidInputException)
```
GET http://localhost:8080/api/student/-5
```
Response (400 Bad Request):
```json
{
  "timestamp": "2025-01-01T10:00:00",
  "message": "Invalid input: Student ID must be a positive number. Received: -5",
  "statusCode": 400,
  "error": "Invalid Input",
  "path": "/api/student/-5"
}
```

### ✅ Search by name
```
GET http://localhost:8080/api/student/search?name=Priya
```

### ❌ Invalid name with numbers
```
GET http://localhost:8080/api/student/search?name=abc123
```
