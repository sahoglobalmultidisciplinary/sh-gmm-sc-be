package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.OptimizationRecommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OptimizationRecommendationRepository extends JpaRepository<OptimizationRecommendation, String> {
}
