package com.preetham.aicodereview.service;

import com.preetham.aicodereview.dto.ReviewResponse;

import java.util.List;

public interface ReviewService {

    ReviewResponse reviewProject(Long projectId);

    ReviewResponse regenerateReview(Long projectId);

    List<ReviewResponse> getReviews(Long projectId);

}