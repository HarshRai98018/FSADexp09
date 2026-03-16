# Student Exception Handling API (Beginner Level)

Simple Spring Boot project showing global exception handling with `@ControllerAdvice`.

## Package

- `com.klu.studentapi`

## Database

- MySQL
- Database: `student_db`
- Username: `root`
- Password: `Harsh@8520`

## Tasks Covered

1. `StudentNotFoundException` created.
2. `GET /student/{id}` endpoint created.
3. `GlobalExceptionHandler` using `@ControllerAdvice`.
4. `@ExceptionHandler(StudentNotFoundException.class)` added.
5. `InvalidInputException` added and handled.
6. Structured JSON error response with:
- `timestamp`
- `message`
- `statusCode`
7. Valid and invalid ID testing ready.
8. Text ID input testing ready (`/student/abc`).

## Run

```bash
mvn spring-boot:run
```

Server URL: `http://localhost:8083`

## Test URLs

- Valid: `GET /student/1`
- Not Found: `GET /student/999`
- Invalid format: `GET /student/abc`

## Postman

Import:

- `StudentExceptionMySql.postman_collection.json`
