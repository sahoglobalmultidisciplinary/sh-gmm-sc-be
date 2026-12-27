package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.CostAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CostAnalysisRepository extends JpaRepository<CostAnalysis, String> {
}
