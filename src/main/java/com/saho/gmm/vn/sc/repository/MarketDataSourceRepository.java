package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.MarketDataSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarketDataSourceRepository extends JpaRepository<MarketDataSource, String> {
}
