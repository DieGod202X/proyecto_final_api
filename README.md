# Video Game Store API — Consoles & Games (Evaluation 3)

RESTful API built with **Java**, **Spring Boot**, **Spring Security (JWT)**, **Spring Data JPA (PostgreSQL)**, and **OpenAPI / Swagger UI**.

## Features
- **Stateless JWT Authentication & RBAC:** Role-based access control (`ADMIN` and `USER`) with custom `401 Unauthorized` and `403 Forbidden` JSON responses.
- **Master-Detail Persistence:** Creating or updating a `Consola` automatically persists its nested list of `Juego` records via `CascadeType.ALL`.
- **Semantic OpenAPI Documentation:** Interactive Swagger UI at `/swagger-ui.html` with `@SecurityScheme`, `@Operation`, `@ApiResponse`, `@Parameter`, and nested JSON `@ExampleObject` payloads.
- **Global Exception Handling:** Centralized `@RestControllerAdvice` preventing HTTP `500` errors on invalid primitive types, validation failures, missing entities, or referential integrity conflicts.

## Prerequisites
- Java 17+ (JDK 21 / 27)
- Maven 3.9+
- PostgreSQL running on `localhost:5432` (database `api_segura_db`)

## Getting Started
1. Configure your database credentials in `src/main/resources/application.properties`.
2. Run the application from IntelliJ IDEA or via terminal:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Open Swagger UI in your browser:
   `http://localhost:8080/swagger-ui.html`

## Test Flow
1. Register an `ADMIN` user via `POST /api/v1/auth/register`.
2. Obtain the JWT token via `POST /api/v1/auth/login`.
3. Click **Authorize** in Swagger UI and paste the token.
4. Execute `POST /api/v1/consolas` with nested games to verify cascade persistence.
