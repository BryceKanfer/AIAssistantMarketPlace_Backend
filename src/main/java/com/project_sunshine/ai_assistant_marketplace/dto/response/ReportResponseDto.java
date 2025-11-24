package com.project_sunshine.ai_assistant_marketplace.dto.response;

import com.project_sunshine.ai_assistant_marketplace.data.entity.Report;
import java.time.LocalDateTime;

public record ReportResponseDto(
        Long id,
        Long reporterID,
        Long assistantID,
        LocalDateTime reportDate,
        String description,
        Report.ReportType reportType,
        Report.ReportStatus reportStatus
) {
    public ReportResponseDto(Report report){
        this(
                report.getId(),
                report.getUser().getId(),
                report.getAssistant().getId(),
                report.getDate(),
                report.getDescription(),
                report.getReportType(),
                report.getReportStatus()
        );
    }
}

