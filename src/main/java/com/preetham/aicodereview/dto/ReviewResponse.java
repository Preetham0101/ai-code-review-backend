package com.preetham.aicodereview.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {

    private Long id;

    /**
     * AI Overall Score (0-10)
     */
    private Integer score;

    /**
     * Bugs found by AI
     */
    private String bugs;

    /**
     * Performance Suggestions
     */
    private String performance;

    /**
     * Security Suggestions
     */
    private String security;

    /**
     * Java Best Practices
     */
    private String bestPractices;

    /**
     * AI Improved Code
     */
    private String improvedCode;

    /**
     * Review Created Time
     */
    private LocalDateTime createdAt;

}