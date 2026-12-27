package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.CarrierPerformanceEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarrierPerformanceEvaluationRepository extends JpaRepository<CarrierPerformanceEvaluation, String> {
}
