package com.crowdfunding.campaign_aggregator.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String userName;

    @Column(unique = true)
    private String userEmail;

    private String userPassword;

    private String userRole; // USER / ADMIN

    private Boolean isActive;

    private LocalDateTime createdAt;

    // getters & setters
}
