package com.project_sunshine.ai_assistant_marketplace.dto.request;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import com.project_sunshine.ai_assistant_marketplace.data.entity.User.UserRoles;
import com.project_sunshine.ai_assistant_marketplace.data.entity.User.UserStatus;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@RequiredArgsConstructor
public class UserRequestDto {

    @NotBlank(message = "Username is required")
    @Size(min=5, max = 20,message = "Username must be between 5-20 characters")
    @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Username can only contain letters, numbers, and underscores")
    private final String username;

    @NotBlank(message = "First name is required")
    @Size(min=1, max=50, message = "First name must be between 1-50 characters")
    private final String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min=1, max=50, message = "Last name must be between 1-50 characters")
    private final String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid Email")
    @Size(max=100)
    private final String email;

    @NotBlank(message = "Password is required")
    @Size(min=8, max=100, message = "Password must be between 8-100 characters")
    private final String password;

    @NotNull(message = "Listed agents is required")
    private final List<Long> listedAgentsIds;

    @NotNull(message = "Subscriptions is required")
    private final List<Long> subscriptionsIds;

    @NotNull(message = "Ratings given is required")
    private final List<Long> ratingsGivenIds;

    @NotNull(message = "Reports given is required")
    private final List<Long> reportsGivenIds;

    @NotNull(message = "Date is required")
    private final LocalDateTime date;

    @NotBlank(message = "Address is required")
    @Size(max = 100, message = "Address must be less than 100 characters")
    private final String address;

    @Size(max=500, message= "Profile picture URL must be less than 500 characters")
    private final String profilePictureURL;

    @NotNull(message = "Role is required")
    private final List<UserRoles> roles;

    @NotNull(message = "Status is required")
    private final UserStatus status;

    @NotNull(message = "Cart is required")
    private final Long cartId;

    @NotNull(message = "Purchases is required")
    private final List<Long> purchasesIds;

    @NotNull(message = "Sales is required")
    private final List<Long> salesIds;

    @Size(max=1000, message = "Token must be less than 1000 characters")
    private final String token;
}
