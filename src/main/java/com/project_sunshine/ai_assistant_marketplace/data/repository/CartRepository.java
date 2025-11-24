package com.project_sunshine.ai_assistant_marketplace.data.repository;


import com.project_sunshine.ai_assistant_marketplace.data.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
}
