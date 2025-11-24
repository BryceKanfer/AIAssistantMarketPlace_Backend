package com.project_sunshine.ai_assistant_marketplace.data.repository;

import com.project_sunshine.ai_assistant_marketplace.data.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}
