package com.project_sunshine.ai_assistant_marketplace.dto.request;

import com.project_sunshine.ai_assistant_marketplace.data.entity.AiAssistant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@RequiredArgsConstructor
public class AiAssistantRequestDto {
    @NotBlank(message="Assistant Name is Required")
    @Size(min=3, max = 100,message = "Username must be between 5-100 characters")
    @Pattern(
            regexp = "^[a-zA-Z0-9\\s-_]+$",
            message = "Assistant name can only contain letters, numbers, spaces, hyphens, and underscores"
    )
    private final String name;

    @NotBlank(message = "File name is required")
    @Size(min = 3, max = 255, message = "File name must be between 3-200 characters")
    @Pattern(
            regexp = "^[a-zA-Z0-9\\s-_]+\\.[a-zA-Z0-9]+$",
            message = "File name must be a valid filename with extension"
    )
    private final String fileName;

    @NotNull(message = "Date is required")
    private final LocalDateTime date;

    @NotNull(message = "Purchases count is required")
    private final int purchases;

    @Size(min = 10, max = 1000, message = "Description must be between 10 and 1000 characters")
    private final String description;

    @NotNull(message = "Price is Required")
    @DecimalMin(value = "0.00",message="Price must be at least 0.00")
    private final BigDecimal price;

    @NotNull(message = "Seller ID is required")
    private final Long sellerId;

    @NotNull(message = "Rating ID list is required")
    private final List<Long> ratingIDList;

    @NotNull(message = "Average rating is required")
    private final double avgRating;

    @NotNull(message = "Report ID list is required")
    private final List<Long> reportIdList;

    @NotNull(message="At least one category is Required")
    private final List<AiAssistant.Category> categories;

    @NotNull(message = "Status is required")
    private final AiAssistant.AssistantStatus status;

    @NotNull(message = "Transaction ID list is required")
    private final List<Long> transactionIdList;

    @NotNull(message = "Subscriber ID list is required")
    private final List<Long> subscriberIdList;
}

