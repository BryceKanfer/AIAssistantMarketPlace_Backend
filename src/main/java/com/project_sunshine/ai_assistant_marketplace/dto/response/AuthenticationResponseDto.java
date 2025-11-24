package com.project_sunshine.ai_assistant_marketplace.dto.response;

import com.project_sunshine.ai_assistant_marketplace.data.entity.User;

public record AuthenticationResponseDto(
        UserResponseDto userResponseDTO
){
    public AuthenticationResponseDto(User user){
        this(
                new UserResponseDto(user)
        );
    }
}
