package com.project_sunshine.ai_assistant_marketplace.dto.request;

import com.project_sunshine.ai_assistant_marketplace.data.entity.Transaction;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@RequiredArgsConstructor
public class TransactionRequestDto{

    @NotNull(message = "Buyer ID is required")
    private final Long buyerId;

    @NotNull(message = "Seller ID is required")
    private final Long sellerId;

    @NotNull(message = "AiAssistant ID is required")
    private final Long assistantId;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private final BigDecimal price;

    @NotNull(message = "Date is required")
    private final LocalDateTime date;

    @NotBlank(message = "Payment ID is required")
    private final String paymentId;

    @NotNull(message = "Payment Status is required")
    private final Transaction.PaymentStatus paymentStatus;

    @NotNull(message = "AiAssistant PaymentType required")
    private final Transaction.PaymentType paymentType;
}
