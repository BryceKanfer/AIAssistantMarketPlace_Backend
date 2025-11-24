package com.project_sunshine.ai_assistant_marketplace.dto.request.authentication;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;


@Getter
@RequiredArgsConstructor
public class AuthenticationRequestDto {
    @NotBlank(message="Username is Required")
    @Size(min=5, max = 20,message = "Username must be between 5-20 characters")
    @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Username can only contain letters, numbers, and underscores")
    private final String username;

    @NotBlank(message = "Email is Required")
    @Email(message = "Invalid Email")
    @Size(max=100)
    private final String email;

    @NotBlank(message = "Password is Required")
    @Size(min = 8, max = 100, message = "Password must be greater than 8 characters")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$",
            message = "Password must contain at least one digit, one uppercase letter, one lowercase letter, and one special character"
    )
    private final String password;
}
