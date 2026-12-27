package com.saho.gmm.vn.sc.repository.sc8;

import com.saho.gmm.vn.sc.repository.entity.sc8.PartnerPerformanceEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerPerformanceEvaluationRepository extends JpaRepository<PartnerPerformanceEvaluation, String> {
}
