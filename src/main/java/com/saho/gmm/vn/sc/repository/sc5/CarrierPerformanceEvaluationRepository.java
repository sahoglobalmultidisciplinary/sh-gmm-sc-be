package com.saho.gmm.vn.sc.repository.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.CarrierPerformanceEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarrierPerformanceEvaluationRepository extends JpaRepository<CarrierPerformanceEvaluation, String> {
}
