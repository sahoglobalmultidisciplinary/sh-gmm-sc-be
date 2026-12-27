package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.SupplierPerformanceEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierPerformanceEvaluationRepository extends JpaRepository<SupplierPerformanceEvaluation, String> {
}
