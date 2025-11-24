package com.project_sunshine.ai_assistant_marketplace.data.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.EnumType;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name="ai_assistant")
@RequiredArgsConstructor
public class AiAssistant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="name",nullable = false)
    private String name;

    @Column(name="file_name",nullable = false, unique = true)
    private String fileName;

    @Column(name="date", nullable = false)
    private LocalDateTime date;

    @Column(name="purchases", nullable = false)
    private int purchases;

    @Column(name="description",nullable = false)
    private String description;

    @Column(name="price", nullable = false)
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(nullable = false, name = "seller_id")
    private User seller;

    @OneToMany(mappedBy = "assistant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Rating> ratingList;

    @Column(name="average_rating")
    private double avgRating;

    @OneToMany(mappedBy = "assistant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Report> reportList;

    @ElementCollection
    @CollectionTable(name = "assistant_categories", joinColumns = @JoinColumn(name = "assistant_id"))
    @Enumerated(EnumType.STRING)
    @Column(name="categories",nullable = false)
    private List<Category> categories;

    public enum Category {
        GENERAL, PRODUCTIVITY, CREATIVE, EDUCATION, BUSINESS,
        DEVELOPMENT, HEALTH, FINANCE, ENTERTAINMENT, OTHER
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private AssistantStatus status;

    public enum AssistantStatus{
        ACTIVE,INACTIVE,DELETED,UNDER_REVIEW
    }

    @OneToMany(mappedBy = "assistant", fetch = FetchType.LAZY)
    private List<Transaction> transactions;

    @ManyToMany(mappedBy = "subscriptions")
    private List<User> subscribers;
}
