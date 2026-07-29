package com.preetham.aicodereview.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Project being reviewed
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    /**
     * AI Overall Score (0-10)
     */
    @Column(nullable = false)
    private Integer score;

    /**
     * Bugs found by AI
     */
    @Column(columnDefinition = "TEXT")
    private String bugs;

    /**
     * Performance Suggestions
     */
    @Column(columnDefinition = "TEXT")
    private String performance;

    /**
     * Security Suggestions
     */
    @Column(columnDefinition = "TEXT")
    private String security;

    /**
     * Best Practices
     */
    @Column(columnDefinition = "TEXT")
    private String bestPractices;

    /**
     * AI Improved Code
     */
    @Column(columnDefinition = "TEXT")
    private String improvedCode;

    /**
     * Raw Gemini JSON response (optional but useful for debugging)
     */
    @Column(columnDefinition = "TEXT")
    private String rawResponse;

    /**
     * Review creation time
     */
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

}