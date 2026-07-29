package com.preetham.aicodereview.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AIReviewResult {

    private Integer score;

    private String bugs;

    private String performance;

    private String security;

    private String bestPractices;

    private String improvedCode;

    /**
     * Stores the original JSON returned by Gemini.
     * It is ignored when sending the response to the client.
     */
    @JsonIgnore
    private String rawResponse;
}