package com.preetham.aicodereview.service.impl;

import com.preetham.aicodereview.dto.DashboardResponse;
import com.preetham.aicodereview.dto.ReviewResponse;
import com.preetham.aicodereview.entity.Project;
import com.preetham.aicodereview.entity.Review;
import com.preetham.aicodereview.entity.User;
import com.preetham.aicodereview.repository.ProjectRepository;
import com.preetham.aicodereview.repository.ReviewRepository;
import com.preetham.aicodereview.repository.UserRepository;
import com.preetham.aicodereview.service.DashboardService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final ProjectRepository projectRepository;
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;

    @Override
    public DashboardResponse getDashboard() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new EntityNotFoundException("User not found"));

        List<Project> projects = projectRepository.findByUser(user);

        List<Review> reviews = reviewRepository.findByProjectIn(projects);

        long totalProjects = projects.size();

        long totalReviews = reviews.size();

        double averageScore = reviews.stream()
                .mapToInt(Review::getScore)
                .average()
                .orElse(0);

        int highestScore = reviews.stream()
                .mapToInt(Review::getScore)
                .max()
                .orElse(0);

        int lowestScore = reviews.stream()
                .mapToInt(Review::getScore)
                .min()
                .orElse(0);

        List<ReviewResponse> recentReviews = reviews.stream()
                .sorted(Comparator.comparing(Review::getCreatedAt).reversed())
                .limit(5)
                .map(this::mapToResponse)
                .toList();

        return DashboardResponse.builder()
                .totalProjects(totalProjects)
                .totalReviews(totalReviews)
                .averageScore(Math.round(averageScore * 100.0) / 100.0)
                .highestScore(highestScore)
                .lowestScore(lowestScore)
                .recentReviews(recentReviews)
                .build();
    }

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