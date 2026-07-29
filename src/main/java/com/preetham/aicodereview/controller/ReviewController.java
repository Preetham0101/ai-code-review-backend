package com.preetham.aicodereview.controller;

import com.preetham.aicodereview.dto.ReviewResponse;
import com.preetham.aicodereview.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    /**
     * Generate AI Review.
     * Returns the latest review if one already exists.
     */
    @PostMapping("/{projectId}")
    public ResponseEntity<ReviewResponse> reviewProject(
            @PathVariable Long projectId) {

        ReviewResponse response = reviewService.reviewProject(projectId);

        return ResponseEntity.ok(response);
    }

    /**
     * Force Gemini to generate a new review.
     */
    @PostMapping("/{projectId}/regenerate")
    public ResponseEntity<ReviewResponse> regenerateReview(
            @PathVariable Long projectId) {

        ReviewResponse response =
                reviewService.regenerateReview(projectId);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    /**
     * Get all reviews for a project.
     */
    @GetMapping("/{projectId}")
    public ResponseEntity<List<ReviewResponse>> getReviews(
            @PathVariable Long projectId) {

        List<ReviewResponse> reviews =
                reviewService.getReviews(projectId);

        return ResponseEntity.ok(reviews);
    }
}