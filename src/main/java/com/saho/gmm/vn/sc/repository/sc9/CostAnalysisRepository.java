package com.saho.gmm.vn.sc.repository.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.CostAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CostAnalysisRepository extends JpaRepository<CostAnalysis, String> {
}
