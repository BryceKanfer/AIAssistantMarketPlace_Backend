package com.project_sunshine.ai_assistant_marketplace.dto.response;

import com.project_sunshine.ai_assistant_marketplace.data.entity.*;
import java.time.LocalDateTime;
import java.util.List;

public record UserResponseDto(
        Long userID,
        String username,
        String firstName,
        String lastName,
        String email,
        List<Long> assistantIdList,
        List<Long> subscriptions,
        List<Long> ratingIdList,
        List<Long> reportIdList,
        LocalDateTime date,
        String address,
        String profilePictureUrl,
        List<User.UserRoles> role,
        User.UserStatus status,
        List<Long> purchases,
        List<Long> sales,
        Long cartID
){
    public UserResponseDto(User user){
        this(
                user.getId(),
                user.getUsername(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getListedAgents()
                        .stream()
                        .map(AiAssistant::getId)
                        .toList(),
                user.getSubscriptions()
                        .stream()
                        .map(AiAssistant::getId)
                        .toList(),
                user.getRatingsGiven()
                        .stream()
                        .map(Rating::getId)
                        .toList(),
                user.getReportsGiven()
                        .stream()
                        .map(Report::getId)
                        .toList(),
                user.getDate(),
                user.getAddress(),
                user.getProfilePictureUrl(),
                user.getRole(),
                user.getStatus(),
                user.getPurchases()
                        .stream()
                        .map(Transaction::getId)
                        .toList(),
                user.getSales()
                        .stream()
                        .map(Transaction::getId)
                        .toList(),
                user.getCart().getId()
        );
    }
}