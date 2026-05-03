package com.example.userproject.controller;

import com.example.userproject.dto.CreateUserRequest;
import com.example.userproject.entity.User;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@Slf4j
public class UserController {

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody CreateUserRequest request) {
        log.info("Registering user: {}", request.getUsername());
        // Placeholder returning a created user ID
        return ResponseEntity.created(URI.create("/api/v1/users/1")).body(1L);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        log.info("Fetching user with ID: {}", id);
        return ResponseEntity.ok(new User()); // Placeholder
    }

    @GetMapping("/")
    public ResponseEntity<List<User>> getAllUsers() {
        log.info("Fetching all users");
        return ResponseEntity.ok(Collections.emptyList()); // Placeholder
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody CreateUserRequest request) {
        log.info("Updating user with ID: {}", id);
        return ResponseEntity.ok().build(); // Placeholder
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        log.info("Deleting user with ID: {}", id);
        return ResponseEntity.noContent().build(); // Placeholder
    }
}
