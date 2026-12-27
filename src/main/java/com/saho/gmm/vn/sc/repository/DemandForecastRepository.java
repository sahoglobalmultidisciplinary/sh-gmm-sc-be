package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DemandForecast;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DemandForecastRepository extends JpaRepository<DemandForecast, String> {
}
