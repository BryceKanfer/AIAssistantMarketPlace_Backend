package com.project_sunshine.ai_assistant_marketplace.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class CartRequestDto {
    @NotNull(message="Item Amount is required")
    private final int itemAmount;

    @NotNull(message="User ID is Required")
    private final Long userId;

    @NotNull(message="Cart must contain at least one assistant")
    @Size(min=1,max=100,message="Cart cannot contain more than 100 items")
    private final List<Long> assistantIds;

    @NotNull(message="Total is required")
    private final BigDecimal total;
}