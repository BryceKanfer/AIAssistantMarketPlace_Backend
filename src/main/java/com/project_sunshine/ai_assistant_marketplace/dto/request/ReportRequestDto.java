package com.project_sunshine.ai_assistant_marketplace.dto.request;


import com.project_sunshine.ai_assistant_marketplace.data.entity.Report;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Getter
@RequiredArgsConstructor
public class ReportRequestDto {
    @NotNull(message="User ID is Required")
    private final Long userId;

    @NotNull(message="AI Assistant is Required")
    private final Long assistantId;

    @NotNull(message="Date is Required")
    private final LocalDateTime date;

    @Size(max = 500, message = "Description can be up to 500 characters")
    private final String description;

    @NotNull(message = "Report Type is Required")
    private final Report.ReportType reportType;

    @NotNull(message="Report Status is Required")
    private final Report.ReportStatus reportStatus;
}
