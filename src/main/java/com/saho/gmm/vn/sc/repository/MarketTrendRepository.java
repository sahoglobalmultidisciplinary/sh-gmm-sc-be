package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.MarketTrend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarketTrendRepository extends JpaRepository<MarketTrend, String> {
}
