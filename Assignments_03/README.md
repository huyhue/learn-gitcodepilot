# Building a Multi-Module Spring Boot Application

## Project Structure Explanation

The project uses a standard multi-module Maven setup to enforce a clear separation of concerns, improving maintainability and scalability.

- **core**: Contains domain entities (`User`), Data Transfer Objects (`UserDTO`), enums (`Role`), and custom exceptions (`ResourceNotFoundException`, `ValidationException`). This module is independent and contains no business logic or web dependencies.
- **service**: Depends on `core`. Contains the business logic (`UserService`, `UserServiceImpl`) and data access layer (`UserRepository`).
- **api**: Depends on `service`. Provides the web tier handling routing, REST endpoints (`UserController`), and centralized exception handling (`GlobalExceptionHandler`). Also acts as the application entry point with `@SpringBootApplication`.

## Answers to Questions

1. **How does modularization in Spring Boot improve code maintainability?**
   Modularization breaks the application down into distinct, logical pieces with clear boundaries (e.g. Core, Service, API). This encapsulates dependencies, reduces the chance of code coupling, and makes large codebases easier to navigate. It also allows separate teams to work on independent modules, speeds up builds if only certain modules change, and facilitates module reuse across different projects.

2. **What are some limitations of code generation tools like GitHub Copilot?**
   While Copilot speeds up boilerplate coding (like getters/setters/DTOs), it lacks context about unique business logic or the broader project architecture. It can suggest insecure, deprecated, or inefficient code fragments. Relying on Copilot without manual review can introduce subtle bugs, performance issues, and architectural flaws. It is a powerful assistant but not a replacement for domain knowledge and code review.

3. **What mechanisms can be employed to secure REST APIs in the user management system?**
   - **Authentication & Authorization:** Use tools like Spring Security with JWT (JSON Web Tokens) or OAuth2 to verify user identity and enforce Role-Based Access Control (RBAC). 
   - **Input Validation:** Annotations like `@NotNull` and `@Pattern` avoid mass assignment and injection attacks.
   - **HTTPS/TLS:** Encrypt data in transit.
   - **Rate Limiting:** Protect APIs against Brute-force and DDoS attacks.
   - **Password Hashing:** Store passwords securely using BCrypt or Argon2 (do not store plain text).

## Steps for Running the Application

1. Ensure you have **Java 17** and **Maven** installed.
2. Open a terminal at the root of the project (`c:/Users/PC/Desktop/Huytpg/Assignments_03`).
3. Run `mvn clean install` to build all modules.
4. Navigate to the `api` module: `cd api`.
5. Run the Spring Boot application using: `mvn spring-boot:run`.
   Alternatively, run from root using `mvn -pl api spring-boot:run`.
6. Use the embedded H2 database console at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:testdb`).

## Postman Collection Setup Guide

1. Open Postman.
2. Click **Import** in the top left corner.
3. Select the `User_Management_Postman_Collection.json` file found in the root of the project repository.
4. Run the requests sequentially, or use the collection runner. 
5. Start by using the `Create Valid User` request, followed by fetching, updating, and deleting to test the lifecycle. Test error scenarios using the invalid creation request to ensure validation is working.
