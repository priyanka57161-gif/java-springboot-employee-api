# Employee Management REST API

## Project Overview
Developed a RESTful Employee Management API using Java and Spring Boot to manage employee records through HTTP requests. The application supports CRUD operations with PostgreSQL database integration.

## Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Gradle
- JUnit 5
- Mockito
- GitHub Actions

## Key Features
- Retrieve all employee records
- Add new employee details
- Retrieve employee details by ID
- Update existing employee records
- Delete employee records
- Database operations using Spring Data JPA
- Unit testing using JUnit and Mockito
- Automated build verification using GitHub Actions

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/employees` | Get all employees |
| POST | `/api/employees` | Add a new employee |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee details |
| DELETE | `/api/employees/{id}` | Delete employee |

## Database Configuration
The application uses PostgreSQL for storing employee records.

Configure the following environment variables:
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Testing
Unit tests are written using JUnit 5 and Mockito to verify employee service operations.

## Build & Verification
The project uses Gradle for building and GitHub Actions for automated build verification with Java 17.

## GitHub Repository
https://github.com/priyanka57161-gif/java-springboot-employee-api
