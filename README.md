# Employee Management REST API

## Project Overview

Developed a RESTful Employee Management API using Java and Spring Boot to manage employee information through HTTP requests.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Gradle
- GitHub Actions

## Key Features

- Retrieve all employee records
- Add new employee details
- Retrieve employee details by ID
- Delete employee records
- REST API development using HTTP methods
- Automated build verification using GitHub Actions

## API Endpoints

Method| Endpoint| Description
GET| "/api/employees"| Get all employees
POST| "/api/employees"| Add an employee
GET| "/api/employees/{id}"| Get employee by ID
DELETE| "/api/employees/{id}"| Delete employee

## Implementation

Implemented REST controllers and service-layer logic using Spring Boot. Used Java collections to manage employee records in memory.

## Build & Verification

Configured GitHub Actions to automatically build the project using Gradle and Java 17.

## GitHub Repository

https://github.com/priyanka57161-gif/java-springboot-employee-api
