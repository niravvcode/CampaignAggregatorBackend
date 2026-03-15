package com.crowdfunding.campaign_aggregator.models;

import jakarta.persistence.*;
import jdk.jfr.Category;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "campaigns")
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long campaignId;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Campaign category;

    private BigDecimal amountRaised;

    private BigDecimal targetAmount;

    private String urgencyLevel;

    private String imageUrl;

    private String sourceWebsite;

    @Column(unique = true)
    private String campaignUrl;

    private LocalDateTime createdAt;
    private LocalDate startDate;
    private LocalDate endDate;

    private String status;
    private Boolean isActive;

    // getters & setters
}

