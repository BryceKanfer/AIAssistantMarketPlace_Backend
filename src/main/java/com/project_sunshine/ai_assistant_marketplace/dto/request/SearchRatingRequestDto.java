package com.project_sunshine.ai_assistant_marketplace.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class SearchRatingRequestDto {
    @NotNull(message = "Assistant ID cannot be null")
    private  final Long assistantId;

    @DecimalMin(value = "0.0", message = "Min stars must be at least 0.0")
    @DecimalMax(value = "5.0", message = "Min stars must be no more than 5.0")
    private final Double minStars;

    @DecimalMin(value = "0.0", message = "Max stars must be at least 0.0")
    @DecimalMax(value = "5.0", message = "Max stars must be no more than 5.0")
    private final Double maxStars;
}