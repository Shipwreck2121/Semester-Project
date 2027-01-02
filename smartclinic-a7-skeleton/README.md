# SmartClinic Assignment 7 – Walking Skeleton

## 1. Project Overview

SmartClinic is a clinic queue management system developed
using Java and Spring Boot.

This project demonstrates a layered modular-monolith
architecture through queue registration and queue-position
retrieval.

## 2. Technologies and Requirements

- Java JDK 21
- Apache Maven 3.9.16
- Spring Boot 3.3.5
- Spring Data JPA
- H2 Database
- JUnit 5

## 3. Architecture

The application follows a layered architecture:

HTTP Client → Controller → Service → Repository → H2 Database

The controller handles HTTP requests, the service contains
application logic, the repository handles persistence, and
QueueEntry represents the queue record.

## 4. How to Run

1. Install JDK 21 and Maven 3.9 or later.
2. Open Command Prompt in the project directory.
3. Run the tests:

   mvn clean test

4. Start the application:

   mvn spring-boot:run

5. Access the queue-position endpoint:

   http://localhost:8080/api/queue/12/position

## 5. API Endpoints

### Register a queue entry

Method: POST

Endpoint: /api/queue

Example JSON request:

    {
      "queueNumber": 10
    }

### Retrieve queue position

Method: GET

Endpoint: /api/queue/{queueNumber}/position

Example:

    http://localhost:8080/api/queue/10/position

## 6. Testing

Run automated tests using:

    mvn test

The project contains controller, service, repository and
end-to-end tests.

## 7. Limitations

H2 is used for local demonstration and testing.

Authentication, audit logging, real SMS integration and
production database configuration are not implemented.

The system does not diagnose patients or independently
make clinical triage decisions.