package com.crowdfunding.campaign_aggregator.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "scraping_jobs")
public class ScrapingJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobId;

    private String sourceName;
    private String sourceUrl;
    private String jobStatus;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private Integer recordsFetched;

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    // getters & setters
}

