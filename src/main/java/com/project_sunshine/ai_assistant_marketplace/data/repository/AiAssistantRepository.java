package com.project_sunshine.ai_assistant_marketplace.data.repository;

import com.project_sunshine.ai_assistant_marketplace.data.entity.AiAssistant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AiAssistantRepository extends JpaRepository<AiAssistant, Long> {
    Page<AiAssistant> findAll(Specification<AiAssistant> specification,Pageable pageable);
}
