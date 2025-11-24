package com.project_sunshine.ai_assistant_marketplace.dto.response;

import com.project_sunshine.ai_assistant_marketplace.data.entity.Rating;
import java.time.LocalDateTime;

public record RatingResponseDto(
        Long id,
        Long userID,
        Long aiAssistantID,
        LocalDateTime date,
        String description,
        double stars,
        Rating.Status status
) {
    public RatingResponseDto(Rating rating){
        this(
                rating.getId(),
                rating.getUser().getId(),
                rating.getAssistant().getId(),
                rating.getDate(),
                rating.getDescription(),
                rating.getStars(),
                rating.getStatus()
        );
    }
}
