package com.preetham.aicodereview.service.impl;

import com.preetham.aicodereview.dto.AIReviewResult;
import com.preetham.aicodereview.dto.ReviewResponse;
import com.preetham.aicodereview.entity.Project;
import com.preetham.aicodereview.entity.Review;
import com.preetham.aicodereview.entity.User;
import com.preetham.aicodereview.repository.ProjectRepository;
import com.preetham.aicodereview.repository.ReviewRepository;
import com.preetham.aicodereview.repository.UserRepository;
import com.preetham.aicodereview.service.AiReviewService;
import com.preetham.aicodereview.service.ReviewService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ProjectRepository projectRepository;
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final AiReviewService aiReviewService;

    @Override
    public ReviewResponse reviewProject(Long projectId) {

        Project project = getAuthorizedProject(projectId);

        Optional<Review> existingReview =
                reviewRepository.findTopByProjectOrderByCreatedAtDesc(project);

        if (existingReview.isPresent()) {
            return mapToResponse(existingReview.get());
        }

        return generateAndSaveReview(project);
    }

    @Override
    public ReviewResponse regenerateReview(Long projectId) {

        Project project = getAuthorizedProject(projectId);

        return generateAndSaveReview(project);
    }

    @Override
    public List<ReviewResponse> getReviews(Long projectId) {

        Project project = getAuthorizedProject(projectId);

        return reviewRepository.findByProject(project)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Generates a new AI review and stores it.
     */
    private ReviewResponse generateAndSaveReview(Project project) {

        AIReviewResult result =
                aiReviewService.reviewCode(project.getSourceCode());

        Review review = Review.builder()
                .project(project)
                .score(result.getScore())
                .bugs(result.getBugs())
                .performance(result.getPerformance())
                .security(result.getSecurity())
                .bestPractices(result.getBestPractices())
                .improvedCode(result.getImprovedCode())
                .rawResponse(result.getRawResponse())
                .build();

        Review savedReview = reviewRepository.save(review);

        return mapToResponse(savedReview);
    }

    /**
     * Fetch project and verify ownership.
     */
    private Project getAuthorizedProject(Long projectId) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Project not found with id: " + projectId));

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new EntityNotFoundException("User not found"));

        if (!project.getUser().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException(
                    "You are not authorized to access this project.");
        }

        return project;
    }

    /**
     * Convert Entity -> DTO
     */
    private ReviewResponse mapToResponse(Review review) {

        return ReviewResponse.builder()
                .id(review.getId())
                .score(review.getScore())
                .bugs(review.getBugs())
                .performance(review.getPerformance())
                .security(review.getSecurity())
                .bestPractices(review.getBestPractices())
                .improvedCode(review.getImprovedCode())
                .createdAt(review.getCreatedAt())
                .build();
    }
}