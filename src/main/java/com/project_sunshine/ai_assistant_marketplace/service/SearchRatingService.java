package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.data.entity.Rating;
import com.project_sunshine.ai_assistant_marketplace.data.repository.AiAssistantRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.RatingRepository;
import com.project_sunshine.ai_assistant_marketplace.dto.request.SearchRatingRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.RatingResponseDto;
import jakarta.persistence.criteria.Predicate;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class SearchRatingService {
    private final RatingRepository ratingRepository;
    private final AiAssistantRepository assistantRepository;

    public Page<RatingResponseDto> searchRating(SearchRatingRequestDto searchRequest, Pageable pageable) {
        Specification<Rating> spec = complexSearchSpecification(
                searchRequest.getAssistantId(),
                searchRequest.getMinStars(),
                searchRequest.getMaxStars()
        );
        Page<Rating> ratingPage = ratingRepository.findAll(spec, pageable);
        return ratingPage.map(RatingResponseDto::new);
    }

    private Specification<Rating> complexSearchSpecification(
            Long assistantId,
            Double minStars,
            Double maxStars
    ) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(criteriaBuilder.equal(root.get("status"), Rating.Status.ACTIVE));
            predicates.add(criteriaBuilder.equal(root.get("assistant"), assistantRepository.findById(assistantId)));
            if (minStars != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("stars"), minStars));
            }
            if (maxStars != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("stars"), maxStars));
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
