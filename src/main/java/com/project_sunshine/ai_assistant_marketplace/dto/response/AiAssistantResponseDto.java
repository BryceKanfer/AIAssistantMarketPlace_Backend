package com.project_sunshine.ai_assistant_marketplace.dto.response;

import com.project_sunshine.ai_assistant_marketplace.data.entity.AiAssistant;
import com.project_sunshine.ai_assistant_marketplace.data.entity.Rating;
import com.project_sunshine.ai_assistant_marketplace.data.entity.Report;
import com.project_sunshine.ai_assistant_marketplace.data.entity.Transaction;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record AiAssistantResponseDto(
        Long id,
        String name,
        String fileName,
        LocalDateTime date,
        int purchases,
        String description,
        BigDecimal price,
        Long sellerId,
        List<Long> ratingIDList,
        double avgRating,
        List<Long> reportIdList,
        List<AiAssistant.Category> categories,
        AiAssistant.AssistantStatus status,
        List<Long> transactionIDList
) {
    public AiAssistantResponseDto(AiAssistant assistant){
        this(
                assistant.getId(),
                assistant.getName(),
                assistant.getFileName(),
                assistant.getDate(),
                assistant.getPurchases(),
                assistant.getDescription(),
                assistant.getPrice(),
                assistant.getSeller().getId(),
                assistant.getRatingList()
                        .stream()
                        .map(Rating::getId)
                        .toList(),
                assistant.getAvgRating(),
                assistant.getReportList()
                        .stream()
                        .map(Report::getId)
                        .toList(),
                assistant.getCategories(),
                assistant.getStatus(),
                assistant.getTransactions()
                        .stream()
                        .map(Transaction::getId)
                        .toList()
        );
    }
}
