# Building a Multi-Module Spring Boot Application - E-Commerce Expansion

## Project Structure Explanation

The project uses a standard multi-module Maven setup to enforce a clear separation of concerns, improving maintainability and scalability.

- **core**: Contains domain entities (`User`, `Product`, `Category`, `Order`, `OrderItem`), Data Transfer Objects, enums (`Role`, `OrderStatus`), and custom exceptions. This module is independent and contains no business logic or web dependencies.
- **service**: Depends on `core`. Contains the business logic (`UserService`, `ProductService`, `OrderService`, plus scheduled tasks) and data access repositories.
- **api**: Depends on `service`. Provides the web tier handling routing, REST endpoints (`UserController`, `ProductController`, `OrderController`), and centralized exception handling. Also acts as the application entry point with `@SpringBootApplication` where caching and scheduling are enabled.

## Answers to Assignment 2 Questions

1. **Why is it important to use @Transactional on service methods that modify multiple entities (e.g., creating an Order and updating Product stock)? What could go wrong without it?**
   Using `@Transactional` ensures that a series of database operations (like deducting product stock and creating an order) are treated as a single unit or transaction. If any operation fails (e.g., placing the order succeeds but the database crashes before updating stock, or vice versa), the transaction is rolled back, restoring the database to its previous logical state. Without it, you risk partial updates (data anomaly), leading to corrupted application state—for instance, users paying for an item but the stock not reducing, causing overselling.

2. **Explain the difference between a JPQL query and a Native SQL query in a @Query annotation. When would you choose one over the other?**
   - **JPQL (Java Persistence Query Language):** Queries perform against JPA entity objects rather than database tables. They are DB-agnostic, meaning the same JPQL will work across MySQL, PostgreSQL, H2, etc. It provides better type safety and integration with object-oriented paradigms.
   - **Native SQL:** Queries are written in the exact SQL dialect of the underlying database. They query the tables directly.
   - **When to choose:** You should use JPQL by default for portability and ease of object mapping. Choose Native SQL when you need to leverage database-specific functions, perform highly complex joining/reporting that JPQL doesn't easily support, or optimize for raw speed.

3. **In the context of our OrderItem entity, why is storing the price directly better than just linking to the Product entity and fetching its price?**
   Storing the price directly in the `OrderItem` produces a historical snapshot of what the customer paid at the exact time of purchase. If you only linked to the Product entity and its price was updated the next day, fetching the OrderItem would wrongly reflect the new price. Saving the snapshot preserves the immutable record of the transaction.

## E-Commerce APIs Documentation

### Products & Categories API
- **POST /api/products/categories**: Create a new category (supports parent-child relationships).
- **GET /api/products/categories**: Fetch all cached categories.
- **POST /api/products**: Create a new product.
- **GET /api/products**: Search and filter products with parameters `keyword`, `categoryId`, `minPrice`, `maxPrice`, supporting pagination and sorting.
- **GET /api/products/top-selling**: Gets the top 5 selling products based on historical order data using a native SQL query.

### Orders API
- **POST /api/orders**: Place an order (supports multiple items, validates stock, captures price snapshots).
- **GET /api/orders?userId={id}**: Fetch the order history of a specific user.

*Note: A scheduled task runs hourly to automatically cancel PENDING orders older than 24 hours, returning the stock.*

## Steps for Running the Application

1. Ensure you have **Java 17** and **Maven** installed.
2. Open a terminal at the root of the project.
3. Run `mvn clean install` to build all modules.
4. Navigate to the `api` module: `cd api`.
5. Run the Spring Boot application using: `mvn spring-boot:run`.
   Alternatively, run from root using `mvn -pl api spring-boot:run`.
6. Use the embedded H2 database console at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:testdb`).

## Postman Collection Setup Guide

1. Open Postman.
2. Click **Import** in the top left corner.
3. Select the `ECommerce_Postman_Collection.json` file found in the root of the project repository.
4. Run the requests sequentially, testing User creation, Category and Product setups, and successful/failed Order placements.
