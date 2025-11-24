package com.project_sunshine.ai_assistant_marketplace.service;

import com.project_sunshine.ai_assistant_marketplace.data.repository.AiAssistantRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.CartRepository;
import com.project_sunshine.ai_assistant_marketplace.data.repository.RatingRepository;
import com.project_sunshine.ai_assistant_marketplace.dto.request.authentication.AuthenticationRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.request.UserRequestDto;
import com.project_sunshine.ai_assistant_marketplace.dto.request.authentication.PasswordResetDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.AuthenticationResponseDto;
import com.project_sunshine.ai_assistant_marketplace.dto.response.UserResponseDto;
import com.project_sunshine.ai_assistant_marketplace.data.entity.User;
import com.project_sunshine.ai_assistant_marketplace.data.repository.UserRepository;
import com.project_sunshine.ai_assistant_marketplace.exception.JwtAuthenticationException;
import com.project_sunshine.ai_assistant_marketplace.exception.ResourceNotFoundException;
import com.project_sunshine.ai_assistant_marketplace.security.jwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;


@Service
@Transactional
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;
    private final AiAssistantRepository aiAssistantRepository;
    private final RatingRepository ratingRepository;
    private final CartRepository cartRepository;

    public UserResponseDto registerNewUser(UserRequestDto userRequestDto) {
        if (!isUsernameAvailable(userRequestDto.getUsername())) {
            throw new JwtAuthenticationException("Username already taken");
        }
        if (!isEmailAvailable(userRequestDto.getEmail())) {
            throw new JwtAuthenticationException("Email already registered");
        }
        var user=new User();
        updateUserFromDto(user,userRequestDto);
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        user.setToken(jwtUtil.generateToken(user.getUsername()));
        emailService.sendWelcomeEmail(user);
        emailService.sendEmailVerification(user, user.getToken());
        return new UserResponseDto(userRepository.save(user));
    }

    public AuthenticationResponseDto authenticateUser(AuthenticationRequestDto authenticationRequestDto) {
        User user;
        if (authenticationRequestDto.getUsername() != null && !authenticationRequestDto.getUsername().trim().isEmpty()) {
            user = userRepository.findByUsername(authenticationRequestDto.getUsername())
                    .orElseThrow(() -> new ResourceNotFoundException("User",null));
        } else if (authenticationRequestDto.getEmail() != null && !authenticationRequestDto.getEmail().trim().isEmpty()) {
            user = userRepository.findByEmail(authenticationRequestDto.getEmail())
                    .orElseThrow(() -> new ResourceNotFoundException("User",null));
        } else {
            throw new JwtAuthenticationException("Username or email is required");
        }

        if (!passwordEncoder.matches(authenticationRequestDto.getPassword(), user.getPassword())) {
            throw new JwtAuthenticationException("Invalid password");
        }

        user.setToken(jwtUtil.generateToken(user.getUsername()));
        return new AuthenticationResponseDto(userRepository.save(user));
    }

    public void resetPassword(PasswordResetDto passwordResetDto) {
        var user = userRepository.findById(passwordResetDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User",passwordResetDto.getUserId()));
        if(!passwordEncoder.matches(passwordResetDto.getOldPassword(),user.getPassword())){
            throw new JwtAuthenticationException("Invalid password");
        }
        if(!passwordResetDto.getNewPassword().equals(passwordResetDto.getConfirmPassword())){
            throw new JwtAuthenticationException("Passwords do not match");
        }
        user.setPassword(passwordEncoder.encode(passwordResetDto.getNewPassword()));
        userRepository.save(user);
    }

    public void initiatePasswordReset(User user) {
        emailService.sendPasswordResetEmail(user, user.getToken());
    }

    private boolean isUsernameAvailable(String username) {
        return userRepository.findByUsername(username).isEmpty();
    }

    private boolean isEmailAvailable(String email) {
        return userRepository.findByEmail(email).isEmpty();
    }

    private void updateUserFromDto(User user, UserRequestDto userRequestDto){
        user.setUsername(userRequestDto.getUsername());
        user.setFirstName(userRequestDto.getFirstName());
        user.setLastName(userRequestDto.getLastName());
        user.setEmail(userRequestDto.getEmail());
        user.setListedAgents(userRequestDto.getListedAgentsIds().stream()
                .map(id -> aiAssistantRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("AiAssistant",id)))
                .toList());
        user.setSubscriptions(userRequestDto.getSubscriptionsIds().stream()
                .map(id -> aiAssistantRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Subscription",id)))
                .toList());
        user.setRatingsGiven(userRequestDto.getRatingsGivenIds().stream()
                .map(id -> ratingRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Rating",id)))
                .toList());
        user.setDate(userRequestDto.getDate());
        user.setAddress(userRequestDto.getAddress());
        user.setProfilePictureUrl(userRequestDto.getProfilePictureURL());
        user.setRole(userRequestDto.getRoles());
        user.setStatus(userRequestDto.getStatus());
        user.setPurchases(new ArrayList<>());
        user.setSales(new ArrayList<>());
        user.setToken(userRequestDto.getToken());
    }
}
