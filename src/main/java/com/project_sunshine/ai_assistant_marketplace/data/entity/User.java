package com.project_sunshine.ai_assistant_marketplace.data.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.EnumType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@RequiredArgsConstructor
@Table(name="user")
public class User{
    //Instance Variables:
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name = "username", nullable = false, unique=true)
    private String username;

    @Column(name="first_name", nullable = false)
    private String firstName;

    @Column(name= "last_name",nullable = false)
    private String lastName;

    @Column(name="email", nullable = false, unique=true)
    private String email;

    @Column(nullable = false)
    private String password;

    @OneToMany(mappedBy = "seller", cascade = CascadeType.ALL)
    private List<AiAssistant> listedAgents;

    @ManyToMany
    @JoinTable(
            name = "user_subscriptions",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "assistant_id")
    )
    private List<AiAssistant> subscriptions;

    @OneToMany(mappedBy = "user")
    private List<Rating> ratingsGiven;

    @OneToMany(mappedBy = "user")
    private List<Report> reportsGiven;

    @Column(name="date",nullable = false)
    private LocalDateTime date;

    @Column(name="billing_address",nullable = false)
    private String address; //For Billing Address

    @Column(name="profile_picture_url",nullable = true)
    private String profilePictureUrl;

    @ElementCollection
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Enumerated(EnumType.STRING)
    @Column(name="roles",nullable = false)
    private List<UserRoles> role;

    public enum UserRoles{
        CUSTOMER,ADMIN,SELLER
    }

    @Enumerated(EnumType.STRING)
    @Column(name="status",nullable=false)
    private UserStatus status;

    public enum UserStatus{
        ACTIVE,INACTIVE,DELETED
    }

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name="cart",unique = true)
    private Cart cart;

    @OneToMany(mappedBy = "buyer")
    private List<Transaction> purchases;

    @OneToMany(mappedBy = "seller")
    private List<Transaction> sales;

    @Column(name="token")
    private String token;

}


