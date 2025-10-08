# Global Exception Handler Documentation

## Overview
This project implements a comprehensive global exception handling system using Spring Boot's `@RestControllerAdvice` annotation. The system provides consistent error responses across all REST endpoints and handles various types of exceptions that can occur in the application.

## Components

### 1. Custom Exception Classes

#### `CustomException`
- Base exception class for all custom exceptions
- Contains error code and message
- Located: `src/main/java/com/example/multiple_db/exception/CustomException.java`

#### `ResourceNotFoundException`
- Thrown when a requested resource is not found
- HTTP Status: 404 (Not Found)
- Error Code: `RESOURCE_NOT_FOUND`

#### `ValidationException`
- Thrown when validation fails
- HTTP Status: 400 (Bad Request)
- Error Code: `VALIDATION_ERROR`

#### `DatabaseException`
- Thrown when database operations fail
- HTTP Status: 500 (Internal Server Error)
- Error Code: `DATABASE_ERROR`

### 2. Error Response DTO

#### `ErrorResponse`
- Standardized error response format
- Contains: timestamp, status, error, errorCode, message, path, details
- Located: `src/main/java/com/example/multiple_db/dto/ErrorResponse.java`

### 3. Global Exception Handler

#### `GlobalExceptionHandler`
- Centralized exception handling using `@RestControllerAdvice`
- Handles all types of exceptions across the application
- Located: `src/main/java/com/example/multiple_db/exception/GlobalExceptionHandler.java`

## Handled Exception Types

### Custom Exceptions
- `ResourceNotFoundException` → 404 Not Found
- `ValidationException` → 400 Bad Request
- `DatabaseException` → 500 Internal Server Error
- `CustomException` → 400 Bad Request

### JPA/Database Exceptions
- `EntityNotFoundException` → 404 Not Found
- `EmptyResultDataAccessException` → 404 Not Found
- `DataIntegrityViolationException` → 409 Conflict
- `DataAccessException` → 500 Internal Server Error

### Validation Exceptions
- `MethodArgumentNotValidException` → 400 Bad Request
- `BindException` → 400 Bad Request

### HTTP Exceptions
- `HttpRequestMethodNotSupportedException` → 405 Method Not Allowed
- `HttpMediaTypeNotSupportedException` → 415 Unsupported Media Type
- `HttpMessageNotReadableException` → 400 Bad Request
- `MissingServletRequestParameterException` → 400 Bad Request
- `MethodArgumentTypeMismatchException` → 400 Bad Request
- `NoHandlerFoundException` → 404 Not Found

### General Exceptions
- `IllegalArgumentException` → 400 Bad Request
- `IllegalStateException` → 409 Conflict
- `Exception` (catch-all) → 500 Internal Server Error

## Service Layer Integration

Both `PatientServiceImpl` and `DoctorServiceImpl` have been updated to use custom exceptions:

### Validation
- Null checks for entities and IDs
- Positive number validation for IDs

### Database Operations
- Wrapped in try-catch blocks
- Convert `DataAccessException` to `DatabaseException`
- Check existence before delete operations

### Error Scenarios
- Invalid IDs throw `ValidationException`
- Database errors throw `DatabaseException`
- Missing resources throw `ResourceNotFoundException`

## Example Error Responses

### Resource Not Found (404)
```json
{
  "timestamp": "2024-01-15 10:30:45",
  "status": 404,
  "error": "Not Found",
  "errorCode": "RESOURCE_NOT_FOUND",
  "message": "Patient not found with id: '123'",
  "path": "/api/patients/123"
}
```

### Validation Error (400)
```json
{
  "timestamp": "2024-01-15 10:30:45",
  "status": 400,
  "error": "Bad Request",
  "errorCode": "VALIDATION_ERROR",
  "message": "Patient ID must be a positive number",
  "path": "/api/patients/-1"
}
```

### Database Error (500)
```json
{
  "timestamp": "2024-01-15 10:30:45",
  "status": 500,
  "error": "Internal Server Error",
  "errorCode": "DATABASE_ERROR",
  "message": "Database operation failed: Connection timeout",
  "path": "/api/patients"
}
```

## Usage in Controllers

Controllers can simply throw custom exceptions, and the global handler will automatically convert them to appropriate HTTP responses:

```java
@GetMapping("/patients/{id}")
public ResponseEntity<H2Entity> getPatientById(@PathVariable Long id) {
    Optional<H2Entity> patient = patientService.getPatientById(id);
    if (patient.isPresent()) {
        return ResponseEntity.ok(patient.get());
    } else {
        throw new ResourceNotFoundException("Patient", "id", id);
    }
}
```

## Benefits

1. **Consistency**: All error responses follow the same format
2. **Centralization**: All exception handling logic in one place
3. **Maintainability**: Easy to add new exception types or modify responses
4. **Logging**: All exceptions are automatically logged with appropriate levels
5. **Client-Friendly**: Structured error responses with error codes for programmatic handling
6. **Security**: Sensitive internal details are not exposed to clients

## Testing Exception Handling

You can test the exception handling by:

1. Requesting non-existent resources: `GET /api/patients/999999`
2. Sending invalid data: `POST /api/patients` with null body
3. Using invalid IDs: `GET /api/patients/-1`
4. Simulating database errors by stopping the database

The global exception handler will automatically catch and format all these errors appropriately.