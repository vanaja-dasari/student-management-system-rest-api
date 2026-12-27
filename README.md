# Student Management System – Spring Boot RESTAPI

A Student Management System built using Spring Boot, REST APIs, and PostgreSQL. This project provides backend services to manage student records and integrates with an Angular frontend.

## Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- REST API
- Angular (Frontend)

## Features
- Add new students
- View all students
- View student by ID
- Update student details
- Delete student records
- Store student information in PostgreSQL
- REST API integration with Angular

## Student Details
- ID
- Full Name
- Email
- Course
- Age

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Add a student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

## Database Configuration

1. Install PostgreSQL.
2. Create a database named `student_management`.
3. Configure the database connection in `application.properties`.
4. Set the `DB_PASSWORD` environment variable with your PostgreSQL password.

## Run the Application

1. Clone this repository.
2. Open the project in Eclipse or another Java IDE.
3. Configure the PostgreSQL database.
4. Set the `DB_PASSWORD` environment variable.
5. Run `StudentManagementApiApplication.java`.

The application runs at:

`http://localhost:8080`

## Frontend Integration

The backend REST APIs are integrated with an Angular frontend to perform student registration, searching, viewing, editing, and deleting operations.

## Author

Dasari Vanaja

GitHub: https://github.com/vanaja-dasari/student-management-system-rest-api
