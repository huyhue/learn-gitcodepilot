# Assignment 1: Crafting Core Components of a Spring Boot Application

## Questions to Answer

### 1. When generating the UserDTO, Copilot added validation annotations like `@Email` and `@Size`. Why is it better to perform validation at the DTO level (in the Controller layer) rather than directly on the JPA Entity?
Performing validation at the DTO layer is a best practice because:
- **Separation of Concerns:** DTOs are specifically meant for transporting data in and out of the application interface (e.g. from the client to the REST controller). By placing validation checks here, we are validating user inputs immediately upon arrival, rather than waiting until the data trickles down to our domain entities and the database persistence layer.
- **Different Requirements:** The required validation for a REST request (like password complexity, e.g. `@Pattern(regexp = "^(?=.*[0-9])(?=.*[a-zA-Z]).{8,30}$")`) is often not appropriate for an Entity because the entity will likely store a hashed version of the password, which wouldn't pass the complexity validation regex we use for user input.
- **Security:** Validating DTOs prevents invalid or malicious data from ever reaching our domain objects or business logic services. 

### 2. Compare the prompts you used to generate the User entity versus the UserDTO. What keywords or phrases did you find were important to differentiate between a persistence object (Entity) and a data transfer object (DTO)?
For the **Entity**, the key differentiating phrases were:
- `"JPA entity named 'User' for a users table"` 
- `"id (Long, auto-generated)"` indicating a database primary key.
- `"auditing fields 'createdAt' and 'updatedAt' that are automatically managed by JPA"` indicating persistence-layer tracking of insertions/updates.
- `"JPA and Lombok annotations"` ensuring it is an `@Entity`.

For the **DTO**, the crucial keywords were:
- `"A DTO class"` and `"for creating a new user"`, indicating a data transfer purpose.
- `"Use Jakarta Validation annotations"` like `"not blank"`, `"5-20 characters"`, `"must contain at least one digit..."`, setting strict UI/form input constraints using `@NotBlank`, `@Size`, etc. rather than database constraints.

### 3. In the UserController snippet, what is the purpose of returning `ResponseEntity<?>`? How does it offer more control than simply returning a DTO object or a `List<UserDTO>`?
Returning `ResponseEntity<?>` gives us fine-grained control over the entire HTTP response rather than just its body. 
- **HTTP Status Codes:** Instead of Spring automatically defaulting to 200 OK for every successful return from a controller, `ResponseEntity` lets us specify exact statuses such as `201 Created` for registering a user (`ResponseEntity.created(...)`), `204 No Content` for deletions (`ResponseEntity.noContent().build()`), or `404 Not Found` if throwing a custom exception is caught by a handler.
- **Response Headers:** We can inject custom headers, such as the `Location` header containing the URI of the newly created resource following a POST request.
- **Flexibility in Response Body:** Using `<?>` allows dynamic responses, returning a `UserDTO` string/ID on success, but potentially an `ErrorResponse` layout on failure or a generic string when appropriate without strict return type constraints.
