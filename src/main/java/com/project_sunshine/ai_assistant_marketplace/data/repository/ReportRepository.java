package com.project_sunshine.ai_assistant_marketplace.data.repository;

import com.project_sunshine.ai_assistant_marketplace.data.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
}
