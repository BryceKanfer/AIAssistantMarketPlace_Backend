package com.project_sunshine.ai_assistant_marketplace.data.repository;

import com.project_sunshine.ai_assistant_marketplace.data.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Query("select u from User u where u.username = ?1")
    Optional<User> findByUsername(String username);
    @Query("select u from User u where u.email = ?1")
    Optional<User> findByEmail(String email);
}
