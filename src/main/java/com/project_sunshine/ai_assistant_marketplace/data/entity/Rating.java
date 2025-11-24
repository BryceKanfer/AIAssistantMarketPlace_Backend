package com.project_sunshine.ai_assistant_marketplace.data.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import java.time.LocalDateTime;


@Getter
@Setter
@Entity
@RequiredArgsConstructor
@Table(name="rating")
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @ManyToOne
    @JoinColumn(nullable = false, name = "user")
    private User user;

    @ManyToOne
    @JoinColumn(nullable = false, name = "assistant")
    private AiAssistant assistant;

    @Column(name="date",nullable = false)
    private LocalDateTime date;

    @Column(name="description",nullable = true)
    private String description;

    @Column(name="stars",nullable = false)
    private double stars;

    @Enumerated(EnumType.STRING)
    @Column(name = "status" , nullable = false )
    private Status status;

    public enum Status {
        ACTIVE, REPORTED,UNDER_REVIEW, REMOVED
    }

}
