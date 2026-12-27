package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ProductionDistributionPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductionDistributionPlanRepository extends JpaRepository<ProductionDistributionPlan, String> {
}
