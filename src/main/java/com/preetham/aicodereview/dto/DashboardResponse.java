package com.preetham.aicodereview.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {

    private Long totalProjects;

    private Long totalReviews;

    private Double averageScore;

    private Integer highestScore;

    private Integer lowestScore;

    private List<ReviewResponse> recentReviews;
}