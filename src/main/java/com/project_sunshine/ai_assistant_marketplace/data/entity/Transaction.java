package com.project_sunshine.ai_assistant_marketplace.data.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.Column;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Getter
@Setter
@Entity
@RequiredArgsConstructor
@Table(name = "transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(nullable = false, name = "buyer_id")
    private User buyer;

    @ManyToOne
    @JoinColumn(nullable = false, name = "seller_id")
    private User seller;

    @ManyToOne
    @JoinColumn(nullable = false, name="assistant_id")
    private AiAssistant assistant;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "date",nullable = false)
    private LocalDateTime date;

    //**later add a stripeID so once every transaction is confirmed by stripe we get the ID
    @Column (name = "payment_id",unique = true, nullable = false)
    private String paymentId;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status" , nullable = false)
    private PaymentStatus paymentStatus;

    public enum PaymentStatus {
        PENDING, COMPLETED, CANCELLED
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_type",nullable = false)
    private PaymentType paymentType;

    public enum PaymentType {
        ONETIME, SUBSCRIPTION
    }
}
