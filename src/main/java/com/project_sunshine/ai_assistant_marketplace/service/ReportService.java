package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.dto.request.ReportRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.ReportResponseDto;
import com.project_sunshine.ai_assistant_marketplace.data.entity.Report;
import com.project_sunshine.ai_assistant_marketplace.data.repository.AiAssistantRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.ReportRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.UserRepository;
import com.project_sunshine.ai_assistant_marketplace.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;

@Service
@Transactional
@RequiredArgsConstructor
public class ReportService {
    private final ReportRepository reportRepository;
    private final UserRepository userRepository;
    private final AiAssistantRepository assistantRepository;

    public ReportResponseDto createReport(ReportRequestDto reportRequestDto) {
        var report = new Report();
        updateReportFromDto(report,reportRequestDto);
        return new ReportResponseDto(reportRepository.save(report));
    }


    public ReportResponseDto getReportById(Long id) {
        return new ReportResponseDto(reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report",id)));
    }

    public Page<ReportResponseDto> getAllReports(Pageable pageable) {
        return reportRepository.findAll(pageable)
                .map(ReportResponseDto::new);
    }

    public void deleteReport(Long id) {
        var report = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report",id));
        reportRepository.delete(report);
    }

    private void updateReportFromDto(Report report,ReportRequestDto reportRequestDto){
        var user = userRepository.findById(reportRequestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", reportRequestDto.getUserId()));
        report.setUser(user);
        if (user.getReportsGiven() == null) {
            user.setReportsGiven(new ArrayList<>());
        }
        if (!user.getReportsGiven().contains(report)) {
            user.getReportsGiven().add(report);
        }

        var assistant = assistantRepository.findById(reportRequestDto.getAssistantId())
                .orElseThrow(() -> new ResourceNotFoundException("AiAssistant", reportRequestDto.getAssistantId()));
        report.setAssistant(assistant);
        if (assistant.getReportList() == null) {
            assistant.setReportList(new ArrayList<>());
        }
        if (!assistant.getReportList().contains(report)) {
            assistant.getReportList().add(report);
        }

        report.setDate(reportRequestDto.getDate());
        report.setDescription(reportRequestDto.getDescription());
        report.setReportType(reportRequestDto.getReportType());
        report.setReportStatus(reportRequestDto.getReportStatus());
    }
}
