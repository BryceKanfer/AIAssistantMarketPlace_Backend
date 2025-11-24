package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.dto.request.RatingRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.RatingResponseDto;
import com.project_sunshine.ai_assistant_marketplace.data.entity.Rating;
import com.project_sunshine.ai_assistant_marketplace.data.repository.AiAssistantRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.RatingRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.UserRepository;
import com.project_sunshine.ai_assistant_marketplace.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class RatingService {
    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final AiAssistantRepository assistantRepository;

    public RatingResponseDto createRating(RatingRequestDto ratingRequestDto) {
        var rating = new Rating();
        updateRatingFromDto(rating, ratingRequestDto);
        return new RatingResponseDto(ratingRepository.save(rating));
    }

    public RatingResponseDto getRatingById(Long id) {
        return new RatingResponseDto(ratingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rating",id)));
    }

    public Page<RatingResponseDto> getAllRatings(Pageable pageable) {
        return ratingRepository.findAll(pageable)
                .map(RatingResponseDto::new);
    }

    public RatingResponseDto updateRating(Long id, RatingRequestDto ratingRequestDto) {
        var rating = ratingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rating",id));
        updateRatingFromDto(rating,ratingRequestDto);
        ratingRepository.save(rating);
        return new RatingResponseDto(rating);
    }

    public void deleteRating(Long id) {
        var rating = ratingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rating",id));
        ratingRepository.delete(rating);
    }

    private void updateRatingFromDto(Rating rating, RatingRequestDto ratingRequestDto){
        var user = userRepository.findById(ratingRequestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Seller",ratingRequestDto.getUserId()));
        rating.setUser(user);
        if (user.getRatingsGiven() == null || !user.getRatingsGiven().contains(rating)) {
            List<Rating> ratings = user.getRatingsGiven();
            if(ratings==null){
                user.setRatingsGiven(new ArrayList<>(List.of(rating)));
            }
            else{
                ratings.add(rating);
            }
        }
        var assistant = assistantRepository.findById(ratingRequestDto.getAssistantId())
                .orElseThrow(() -> new ResourceNotFoundException("AiAssistant", ratingRequestDto.getAssistantId()));
        rating.setAssistant(assistant);
        if (assistant.getRatingList() == null || !assistant.getRatingList().contains(rating)) {
            var ratings = assistant.getRatingList();
            if(ratings==null){
                assistant.setRatingList(new ArrayList<>(List.of(rating)));
            }
            else{
                ratings.add(rating);
            }
        }
        rating.setDate(ratingRequestDto.getDate());
        rating.setDescription(ratingRequestDto.getDescription());
        rating.setStars(ratingRequestDto.getStars());
        rating.setStatus(ratingRequestDto.getStatus());
    }

}
