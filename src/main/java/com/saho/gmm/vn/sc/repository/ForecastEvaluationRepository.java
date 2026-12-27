package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ForecastEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ForecastEvaluationRepository extends JpaRepository<ForecastEvaluation, String> {
}
