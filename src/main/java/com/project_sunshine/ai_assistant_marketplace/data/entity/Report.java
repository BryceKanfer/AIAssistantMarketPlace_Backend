package com.project_sunshine.ai_assistant_marketplace.data.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@RequiredArgsConstructor
@Table(name = "report")
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name="user",nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(nullable = false, name = "assistant_id")
    private AiAssistant assistant;

    @Column(name="date", nullable = false)
    private LocalDateTime date;

    @Column(name="description", nullable = true)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name="report_type",nullable = false)
    private ReportType reportType;

    @Enumerated(EnumType.STRING)
    @Column(name="report_status",nullable = false)
    private ReportStatus reportStatus;

    public enum ReportType{
        INAPPROPRIATE_CONTENT, SPAM, FAKE_REVIEWS, COPYRIGHT_INFRINGEMENT,
        MISLEADING_INFORMATION, TECHNICAL_ISSUES, SECURITY_CONCERNS, OTHER
    }

    public enum ReportStatus{
        PENDING, UNDER_REVIEW, RESOLVED, DISMISSED, ESCALATED
    }

}
