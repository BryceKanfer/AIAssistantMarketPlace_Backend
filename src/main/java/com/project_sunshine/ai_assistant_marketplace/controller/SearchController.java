package com.project_sunshine.ai_assistant_marketplace.controller;

import com.project_sunshine.ai_assistant_marketplace.dto.request.SearchAiAssistantRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.request.SearchRatingRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.AiAssistantResponseDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.RatingResponseDto;
import com.project_sunshine.ai_assistant_marketplace.service.SearchAssistantService;
import com.project_sunshine.ai_assistant_marketplace.service.SearchRatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/search")
public class SearchController {
    private final SearchAssistantService searchAssistantService;
    private final SearchRatingService searchRatingService;

    @PostMapping("/ai_assistant")
    public Page<AiAssistantResponseDto> searchAssistant(@RequestBody SearchAiAssistantRequestDto searchAiAssistantRequestDto, @PageableDefault(size=20) Pageable pageable) {
        return searchAssistantService.searchAiAssistants(searchAiAssistantRequestDto,pageable);
    }

    @PostMapping("/rating")
    public Page<RatingResponseDto> searchRating(@RequestBody SearchRatingRequestDto searchRatingRequestDto, @PageableDefault(size=20) Pageable pageable) {
        return searchRatingService.searchRating(searchRatingRequestDto, pageable);
    }
}
