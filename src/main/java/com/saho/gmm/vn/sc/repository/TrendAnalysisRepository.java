package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.TrendAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrendAnalysisRepository extends JpaRepository<TrendAnalysis, String> {
}
