package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ProductionPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductionPlanRepository extends JpaRepository<ProductionPlan, String> {
}
