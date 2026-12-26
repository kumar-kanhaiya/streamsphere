package com.streamsphere.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RegisterRequest {
    @NotNull(message = "Name is required")
    private String full_name ;
    @Email(message = "Email is required")
    @NotNull
    private String email;
    @NotNull(message = "password is required")
    private String password;
}
