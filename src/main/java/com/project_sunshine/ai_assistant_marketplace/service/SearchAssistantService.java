package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.data.entity.AiAssistant;
import com.project_sunshine.ai_assistant_marketplace.data.entity.AiAssistant.Category;
import com.project_sunshine.ai_assistant_marketplace.data.repository.AiAssistantRepository;
import com.project_sunshine.ai_assistant_marketplace.dto.request.SearchAiAssistantRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.AiAssistantResponseDto;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class SearchAssistantService {
    private final AiAssistantRepository aiAssistantRepository;

    public Page<AiAssistantResponseDto> searchAiAssistants(SearchAiAssistantRequestDto searchRequest, Pageable pageable) {
        Specification<AiAssistant> spec = complexSearchSpecification(
                searchRequest.getSearchTerm(),
                searchRequest.getCategories(),
                searchRequest.getMinPrice(),
                searchRequest.getMaxPrice()
        );
        Page<AiAssistant> aiAssistantPage = aiAssistantRepository.findAll(spec, pageable);
        return aiAssistantPage.map(AiAssistantResponseDto::new);
    }

    private Specification<AiAssistant> complexSearchSpecification(
            String searchTerm,
            List<Category> categories,
            BigDecimal minPrice,
            BigDecimal maxPrice
    ) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (searchTerm != null && !searchTerm.trim().isEmpty()) {
                predicates.add(searchTermSpecification(searchTerm).toPredicate(root, query, criteriaBuilder));
            }
            if (categories != null && !categories.isEmpty()) {
                predicates.add(root.get("category").in(categories));
            }
            predicates.add(criteriaBuilder.equal(root.get("status"), AiAssistant.AssistantStatus.ACTIVE));
            if (minPrice != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice));
            }
            if (maxPrice != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice));
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    private Specification<AiAssistant> searchTermSpecification(String searchTerm) {
        return (root, query, criteriaBuilder) -> {
            if (searchTerm == null || searchTerm.trim().isEmpty()) {
                return criteriaBuilder.conjunction();//
            }
            String lowerSearchTerm = "%" + searchTerm.toLowerCase() + "%";
            Predicate namePredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("name")), lowerSearchTerm);
            Predicate descriptionPredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("description")), lowerSearchTerm);
            Predicate usernamePredicate = criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("creator").get("username")), lowerSearchTerm);//
            return criteriaBuilder.or(namePredicate, descriptionPredicate, usernamePredicate);
        };
    }
}
