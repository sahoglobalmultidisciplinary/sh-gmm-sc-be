package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PartnerPerformanceEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerPerformanceEvaluationRepository extends JpaRepository<PartnerPerformanceEvaluation, String> {
}
