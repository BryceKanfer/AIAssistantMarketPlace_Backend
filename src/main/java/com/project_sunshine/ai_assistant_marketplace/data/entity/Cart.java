package com.project_sunshine.ai_assistant_marketplace.data.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import jakarta.persistence.FetchType;
import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Entity
@RequiredArgsConstructor
@Table(name= "cart")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name="item_amount",nullable = false)
    private int itemAmount;

    @OneToOne(mappedBy = "cart")
    private User user;

    @ManyToMany(fetch=FetchType.LAZY)
    @JoinTable(
            name = "cart_assistants",
            joinColumns = @JoinColumn(name = "cart_id"),
            inverseJoinColumns = @JoinColumn(name = "assistant_id")
    )
    private List<AiAssistant> assistants;

    @Column(name="total",nullable = false)
    private BigDecimal total;

}