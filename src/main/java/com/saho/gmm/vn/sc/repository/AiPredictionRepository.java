package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.AiPrediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AiPredictionRepository extends JpaRepository<AiPrediction, String> {
}
