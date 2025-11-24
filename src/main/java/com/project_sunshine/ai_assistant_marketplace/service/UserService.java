package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.data.entity.*;
import com.project_sunshine.ai_assistant_marketplace.data.repository.TransactionRepository;
import com.project_sunshine.ai_assistant_marketplace.dto.request.UserRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.UserResponseDto;
import com.project_sunshine.ai_assistant_marketplace.data.repository.UserRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.AiAssistantRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.RatingRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.ReportRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.CartRepository;
import com.project_sunshine.ai_assistant_marketplace.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;
    private final AiAssistantRepository aiAssistantRepository;
    private final RatingRepository ratingRepository;
    private final ReportRepository reportRepository;
    private final CartRepository cartRepository;

    public UserResponseDto getUserById(Long id) {
        return new UserResponseDto(userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User",id)));
    }

    public Page<UserResponseDto> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(UserResponseDto::new);
    }

    public UserResponseDto updateUser(Long id, UserRequestDto userRequestDto) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User",id));
        updateUserFromDto(user, userRequestDto);
        return new UserResponseDto(user);
    }

    public void deleteUser(Long id) {
        var user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User",id));
        userRepository.delete(user);
    }

    private void updateUserFromDto(User user, UserRequestDto userRequestDto) {
        user.setUsername(userRequestDto.getUsername());
        user.setFirstName(userRequestDto.getFirstName());
        user.setEmail(userRequestDto.getEmail());
        user.setLastName(userRequestDto.getLastName());
        user.setPassword(userRequestDto.getPassword());

        // listedAgents (User <-> AiAssistant)
        List<AiAssistant> listedAgents = userRequestDto.getListedAgentsIds() == null ? null :
                userRequestDto.getListedAgentsIds().stream()
                        .map(id -> aiAssistantRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("AiAssistant", id)))
                        .toList();
        user.setListedAgents(listedAgents);
        if (listedAgents != null) {
            for (AiAssistant assistant : listedAgents) {
                if (assistant.getSeller() != user) {
                    assistant.setSeller(user);
                }
            }
        }

        // subscriptions (User <-> AiAssistant)
        List<AiAssistant> subscriptions = userRequestDto.getSubscriptionsIds() == null ? null :
                userRequestDto.getSubscriptionsIds().stream()
                        .map(id -> aiAssistantRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("AiAssistant", id)))
                        .toList();
        user.setSubscriptions(subscriptions);
        if (subscriptions != null) {
            for (AiAssistant assistant : subscriptions) {
                if (assistant.getSubscribers() == null || !assistant.getSubscribers().contains(user)) {
                    List<User> subscribers = assistant.getSubscribers();
                    if (subscribers == null) {
                        assistant.setSubscribers(new java.util.ArrayList<>(List.of(user)));
                    } else {
                        subscribers.add(user);
                    }
                }
            }
        }

        // ratingsGiven (User <-> Rating)
        List<Rating> ratingsGiven = userRequestDto.getRatingsGivenIds() == null ? null :
                userRequestDto.getRatingsGivenIds().stream()
                        .map(id -> ratingRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Rating", id)))
                        .toList();
        user.setRatingsGiven(ratingsGiven);
        if (ratingsGiven != null) {
            for (Rating rating : ratingsGiven) {
                if (rating.getUser() != user) {
                    rating.setUser(user);
                }
            }
        }

        // reportsGiven (User <-> Report)
        List<Report> reportsGiven = userRequestDto.getReportsGivenIds() == null ? null :
                userRequestDto.getReportsGivenIds().stream()
                        .map(id -> reportRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Report", id)))
                        .toList();
        user.setReportsGiven(reportsGiven);
        if (reportsGiven != null) {
            for (Report report : reportsGiven) {
                if (report.getUser() != user) {
                    report.setUser(user);
                }
            }
        }
        user.setDate(userRequestDto.getDate());
        user.setAddress(userRequestDto.getAddress());
        user.setProfilePictureUrl(userRequestDto.getProfilePictureURL());
        user.setRole(userRequestDto.getRoles());
        user.setStatus(userRequestDto.getStatus());
        Cart cart = userRequestDto.getCartId() == null ? null :
                cartRepository.findById(userRequestDto.getCartId())
                        .orElseThrow(() -> new ResourceNotFoundException("Cart", userRequestDto.getCartId()));
        user.setCart(cart);
        if (cart != null && cart.getUser() != user) {
            cart.setUser(user);
        }

        // purchases (User <-> Transaction)
        List<Transaction> purchases = userRequestDto.getPurchasesIds() == null ? null :
                userRequestDto.getPurchasesIds().stream()
                        .map(id -> transactionRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Transaction", id)))
                        .toList();
        user.setPurchases(purchases);
        if (purchases != null) {
            for (Transaction t : purchases) {
                if (t.getBuyer() != user) {
                    t.setBuyer(user);
                }
            }
        }

        // sales (User <-> Transaction)
        List<Transaction> sales = userRequestDto.getSalesIds() == null ? null :
                userRequestDto.getSalesIds().stream()
                        .map(id -> transactionRepository.findById(id)
                                .orElseThrow(() -> new ResourceNotFoundException("Transaction", id)))
                        .toList();
        user.setSales(sales);
        if (sales != null) {
            for (Transaction t : sales) {
                if (t.getSeller() != user) {
                    t.setSeller(user);
                }
            }
        }
        user.setToken(userRequestDto.getToken());
    }

}
