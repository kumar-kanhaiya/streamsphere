package com.streamsphere.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public class LoginRequest {
    @NotNull(message = "Email is required")
    @Email(message = "Email should be in formate")
    private String email;
    @NotNull(message = "password is required")
    private String password;
}
