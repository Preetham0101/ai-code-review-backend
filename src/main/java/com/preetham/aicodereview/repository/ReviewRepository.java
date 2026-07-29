package com.preetham.aicodereview.repository;

import com.preetham.aicodereview.entity.Project;
import com.preetham.aicodereview.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByProject(Project project);

    Optional<Review> findTopByProjectOrderByCreatedAtDesc(Project project);

    List<Review> findByProjectIn(List<Project> projects);

    Long countByProjectIn(List<Project> projects);

}