package com.example.userproject.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateUserRequest {
    @NotBlank
    @Size(min = 5, max = 20)
    private String username;

    @NotBlank
    @Size(min = 8, max = 30)
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-zA-Z]).{8,30}$", message = "must contain at least one digit and one letter")
    private String password;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String fullName;
}
