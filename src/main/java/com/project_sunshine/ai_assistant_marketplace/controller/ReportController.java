package com.project_sunshine.ai_assistant_marketplace.controller;

import com.project_sunshine.ai_assistant_marketplace.dto.request.ReportRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.ReportResponseDto;
import com.project_sunshine.ai_assistant_marketplace.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RequestMapping("/report")
@RequiredArgsConstructor
@RestController
public class ReportController {
    private final ReportService reportService;

    @PostMapping
    public ResponseEntity<ReportResponseDto> createReport(@RequestBody ReportRequestDto reportRequestDto) {
        ReportResponseDto responseDTO=reportService.createReport(reportRequestDto);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(responseDTO.id())
                .toUri();
        return ResponseEntity.created(uri).body(responseDTO);
    }

    @GetMapping("/{id}")
    public ReportResponseDto getReportById(@PathVariable Long id) {
        return reportService.getReportById(id);
    }

    @GetMapping
    public Page<ReportResponseDto> getAllReport(@PageableDefault(size = 20) Pageable pageable) {
        return reportService.getAllReports(pageable);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        reportService.deleteReport(id);
        return ResponseEntity.noContent().build();
    }
}
