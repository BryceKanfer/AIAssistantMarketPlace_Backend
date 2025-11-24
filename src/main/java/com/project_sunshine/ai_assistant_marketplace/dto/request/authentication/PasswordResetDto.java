package com.project_sunshine.ai_assistant_marketplace.dto.request.authentication;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class PasswordResetDto {
    @NotNull
    private final Long userId;

    @NotBlank
    private final String oldPassword;

    @NotBlank
    private final String newPassword;

    @NotBlank
    private final String confirmPassword;
}
