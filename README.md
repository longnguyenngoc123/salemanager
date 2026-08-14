# Sale Lead Management System

A Spring Boot RESTful API for handle and manage Sale Lead Info and logging
followup activities 

## Prerequisites

* Ensure that **Java 17 (or higher)** installed.
* Verify your Java installation:
```bash
java -version
```

## How To Run Application

```bash
cd salemanager
mvn clean install
mvn spring-boot:run
```

## How to run Application Test suit
```bash
cd salemanager
mvn clean test
```

## Tech Stack & Justifications

* **Java 17 (LTS):** Core language leveraging modern features, strong performance, and LTS stability.
* **Spring Boot 3:** Enterprise framework providing rapid auto-configuration, dependency injection, and integrated web services.
* **Spring Data JPA & Hibernate:** Simplifies data persistence and ORM mappings without redundant SQL boilerplate.
* **Documentation OpenAPI (Swagger UI):** Interactive documentation and test harness available directly at runtime.
* **Project Lombok:** Eliminates boilerplate code for models, DTOs, and logging wrappers (`@Slf4j`).
* **JUnit 5 & Mockito:** Industry-standard testing framework for unit testing service logic and mocking repository dependencies.
* **H2 database:** Simple to setup and working with
* **SLF4J / Logback:** Structured application logging configured with appropriate severity levels (`INFO`, `WARN`, `ERROR`).

## Architecture Overview & Diagram

The application follows a clean 3-tier layered architecture adhering to Domain-Driven Design (DDD) principles:

```text
                            [ Client / Evaluator ]
                                    │
                                    │ HTTP / REST
                                    ▼
┌────────────────────────────────────────────────────────────────────────┐
│                        Spring Boot API Service                         │
│                                                                        │
│  ┌──────────────────────┐    ┌──────────────────────────────────────┐  │
│  │   Swagger UI / Docs  │    │            REST Controller           │  │
│  │  (/swagger-ui/...)   │    │      (SaleLeadController.java)       │  │
│  └──────────┬───────────┘    └──────────────────┬───────────────────┘  │
│             │                                   │ DTOs                 │
│             └─────────────────┬─────────────────┘                      │
│                               ▼                                        │
│                      ┌──────────────────┐                              │
│                      │  Service Layer   │                              │
│                      │ (SaleLeadService)│                              │
│                      └────────┬─────────┘                              │
│                               │ Entities                               │
│                               ▼                                        │
│                      ┌──────────────────┐                              │
│                      │ Repository Layer │                              │
│                      │   (Spring Data)  │                              │
│                      └────────┬─────────┘                              │
└───────────────────────────────┼────────────────────────────────────────┘
                                │ SQL / JDBC
                                ▼
                       ┌──────────────────┐
                       │ Persistence DB   │
                       │   (H2 / MySQL)   │
                       └──────────────────┘
```

**Component Breakdown:**
- Controller Layer (controller/): Exposes REST endpoints, validates incoming JSON payloads (@Valid), maps HTTP status codes, and delegates execution.
- Service Layer (service/): Implements business domain rules (creating leads, retrieving inbox lists, appending immutable activity logs).
- Data Access Layer (repository/): Interacts with database tables via Spring Data JPA interfaces.
- DTO Layer (dto/): Decouples HTTP request/response payloads from database entities to prevent circular reference loops during serialization.
- Exception Layer (exception/): Centralizes error responses across all controllers using @ControllerAdvice.
- Data Bootstrapper (data/): Automatically populates initial sample leads and activities on application startup via CommandLineRunner.

## Project Structure

```
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com.test.salemanager/
│   │   │       ├── config/                             # Global setup (Swagger/OpenAPI config)
│   │   │       ├── controller/                         # REST API endpoints handling incoming HTTP requests
│   │   │       ├── data/                               # Data bootstrapping (DataInitializer seed data)
│   │   │       ├── dto/                                # Data Transfer Objects for request validation and response mapping
│   │   │       ├── entity/                             # JPA Domain Entities (SaleLead, Activities) mapped to database
│   │   │       ├── exception/                          # Custom exceptions and global error responses
│   │   │       ├── repository/                         # Spring Data JPA repositories for database access
│   │   │       ├── service/                            # Core business logic layer (Interfaces & Implementations)
│   │   │       └── SalemanagerApplication.java         # Spring Boot main entry point
│   │   └── resources/
│   │       └── application.properties                  # Application configuration (Database connection, JPA, server port)
│   └── test/
│       └── java/
│           └── com.test.salemanager/
│               ├── service/                            # Service layer unit tests (JUnit 5 & Mockito)
│               └── SaleLeadServiceImplTest.java        # Spring Boot context load smoke test
├── pom.xml                                             # Maven build configuration and project dependencies
└── README.md                                           # Project overview, API documentation, and setup instructions
```

## Data flow:
* Scenario: Logging a New Follow-up Activity for a Lead:
![img.png](img.png)


## Observability & Production Readiness
Structured Logging: Implemented using SLF4J (@Slf4j) with level-appropriate logging 
(INFO for business operations, WARN for missing resources, and ERROR for unexpected failures).

## AI Collaboration Narrative

### Strategy & Guidance
I used AI as a pair programmer to help me speed up the project setup:
* **Requirement Verification:** Actively cross-checked criteria with AI against my backend implementation to guarantee full alignment with requirement
* **Boilerplate Setup:** Have AI generate boilerplate code following my instruction such as entity, DTO and repository
* **Domain Design:** Advise AI to kept activity logs append-only rather than creating unnecessary update/delete endpoints following the sale lead rule.
* **Configuration Setup:** Have AI generated config setup for connection to database and for configure OpenAPI, Swagger.
* **Data Initialize:** Writing basic data init method and one generated user, than have AI generate more user for testing purpose.

### Verification & Bug Fixing
I actively reviewed and refined all AI output during development:
* **JSON Recursion:** Fix Json Recursion from DTO code generated by AI. This is caused by infinite recursion from to entity refer to each leading to bloated result.
* **Test Alignment:** Caught and fixed failing test assertions after introducing my custom exception.
* **Information Security:** To ensured that JPA entities never leaked directly into HTTP controller responses, I check and updated the AI DTO code.

### Quality Assurance
* **Unit Testing:** Having AI generate simple test, ensure the test was correctly then I follow suit and write some test of mine own.
* **Manual Verification:** Tested all endpoints end-to-end using Swagger UI and with the seeded database records. And review all the criteria and API with AI


## API Documentation

- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

## Sales Lead Management Endpoints

| Method | Endpoint                  | Description              |
|--------|---------------------------|--------------------------|
| GET    | /api/leads                | Get all sale lead        |
| POST   | /api/leads                | Create a sale lead       |
| POST   | /api/auth/{id}/activities | Log follow-up activities |
| GET    | /api/auth/{id}            | Get lead detail with ID  |
