package com.project_sunshine.ai_assistant_marketplace.controller;

import com.project_sunshine.ai_assistant_marketplace.dto.request.RatingRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.RatingResponseDto;
import com.project_sunshine.ai_assistant_marketplace.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RequestMapping("/rating")
@RestController
@RequiredArgsConstructor
public class RatingController {
    private final RatingService ratingService;


    @PostMapping
    public ResponseEntity<RatingResponseDto> createRating(@RequestBody RatingRequestDto createDto) {
        RatingResponseDto responseDTO=ratingService.createRating(createDto);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(responseDTO.id())
                .toUri();
        return ResponseEntity.created(uri).body(responseDTO);
    }

    @GetMapping("/{id}")
    public RatingResponseDto getRating(@PathVariable Long id) {
        return ratingService.getRatingById(id);
    }

    @GetMapping
    public Page<RatingResponseDto> getAllRating(@PageableDefault(size = 20) Pageable pageable) {
        return ratingService.getAllRatings(pageable);
    }

    @PutMapping("/{id}")
    public RatingResponseDto updateRating(@PathVariable Long id, @RequestBody RatingRequestDto ratingRequestDto) {
        return ratingService.updateRating(id,ratingRequestDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RatingResponseDto> deleteRating(@PathVariable Long id) {
        ratingService.deleteRating(id);
        return ResponseEntity.noContent().build();
    }
}
