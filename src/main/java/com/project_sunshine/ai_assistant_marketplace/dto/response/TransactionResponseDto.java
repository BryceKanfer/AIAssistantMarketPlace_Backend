package com.project_sunshine.ai_assistant_marketplace.dto.response;

import com.project_sunshine.ai_assistant_marketplace.data.entity.Transaction;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponseDto(
        Long transactionID,
        Long buyerID,
        Long sellerID,
        Long assistantID,
        BigDecimal price,
        LocalDateTime transactionDate,
        String paymentId,
        Transaction.PaymentStatus status,
        Transaction.PaymentType type
) {

    public TransactionResponseDto(Transaction transaction){
        this(
                transaction.getId(),
                transaction.getBuyer().getId(),
                transaction.getSeller().getId(),
                transaction.getAssistant().getId(),
                transaction.getPrice(),
                transaction.getDate(),
                transaction.getPaymentId(),
                transaction.getPaymentStatus(),
                transaction.getPaymentType()
        );
    }
}
