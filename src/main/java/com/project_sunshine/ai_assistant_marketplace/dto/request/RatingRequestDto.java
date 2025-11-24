package com.project_sunshine.ai_assistant_marketplace.dto.request;

//JVC Imports
import com.project_sunshine.ai_assistant_marketplace.data.entity.Rating;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;

//Lombok Imports
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Getter
@RequiredArgsConstructor
public class RatingRequestDto {
    @NotNull(message="User ID is Required")
    private final Long userId;

    @NotNull(message="AI Assistant ID is Required")
    private final Long assistantId;

    @NotNull(message="Date is Required")
    private final LocalDateTime date;

    @Size(max = 500, message = "Description can be up to 500 character")
    private final String description;

    @NotNull(message="Star Rating is Required")
    @DecimalMin(value="0.0",message="Ratings must be at least 0.0")
    @DecimalMax(value="5.0",message="Ratings must be no more than 5.0")
    private final double stars;

    @NotNull(message="Status is Required")
    private final Rating.Status status;


}
