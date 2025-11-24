package com.project_sunshine.ai_assistant_marketplace.dto.request;

import com.project_sunshine.ai_assistant_marketplace.data.entity.AiAssistant;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Getter
@RequiredArgsConstructor
public class SearchAiAssistantRequestDto {
    @Size(min = 1, message = "Search Term must be at least 1 character")
    private final String searchTerm;

    @Size(min = 1, message = "Categories must be at least 1 character")
    private final List<AiAssistant.Category> categories;

    @DecimalMin(value = "0.00", message = "Min Price must be at least 0.00")
    private final BigDecimal minPrice;

    @DecimalMin(value = "0.00", message = "Min Price must be at least 0.00")
    private final BigDecimal maxPrice;
}
