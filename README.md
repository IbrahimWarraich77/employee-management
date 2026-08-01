# Employee Management System

A simple Employee Management System REST API built with Spring Boot, Spring Data JPA, MySQL, and Maven. This project demonstrates CRUD operations using a layered architecture and DTO pattern.

## Features

- Add Employee
- Get All Employees
- Get Employee By ID
- Update Employee
- Delete Employee
- Request & Response DTO
- MySQL Database Integration
- Spring Data JPA
- Input Validation
- Swagger UI Integration
- Unit Testing with JUnit & Mockito

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok
- Swagger OpenAPI
- JUnit 5
- Mockito
- IntelliJ IDEA
- Postman
- Git & GitHub

## Project Structure

```
src
├── controller
├── service
├── repository
├── entity
├── dto
├── exception
└── resources
```

## API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | /employees | Create Employee |
| GET | /employees | Get All Employees |
| GET | /employees/{id} | Get Employee By ID |
| PUT | /employees/{id} | Update Employee |
| DELETE | /employees/{id} | Delete Employee |

## Testing

The project includes unit testing using:

- JUnit 5
- Mockito

Tested Service Layer:
- EmployeeService

## Database

Database: MySQL

Table:

- employee

Fields:

- id
- name
- email
- department
- salary

## API Testing

The REST APIs were tested using Postman.

## Documentation

Swagger UI is integrated for API documentation.

```
http://localhost:8080/swagger-ui/index.html
```

## Future Improvements

- Spring Security
- JWT Authentication
- Role Based Authorization
- Global Exception Handling
- Pagination & Sorting
- Search & Filter APIs
- Docker
- Deployment on Render/AWS

## Author

Muhammad Ibrahim

GitHub:
https://github.com/IbrahimWarraich77