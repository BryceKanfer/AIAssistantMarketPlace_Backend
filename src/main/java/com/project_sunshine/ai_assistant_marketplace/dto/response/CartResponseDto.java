package com.project_sunshine.ai_assistant_marketplace.dto.response;

import com.project_sunshine.ai_assistant_marketplace.data.entity.Cart;
import java.math.BigDecimal;
import com.project_sunshine.ai_assistant_marketplace.data.entity.AiAssistant;
import java.util.List;

public record CartResponseDto(
        Long id,
        int itemAmount,
        Long userID,
        List<Long> assistantIDList,
        BigDecimal totalCost
) {
    public CartResponseDto(Cart cart){
        this(
                cart.getId(),
                cart.getItemAmount(),
                cart.getUser().getId(),
                cart.getAssistants()
                        .stream()
                        .map(AiAssistant::getId)
                        .toList(),
                cart.getTotal()
        );
    }
}
