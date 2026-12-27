package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DistributionPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistributionPlanRepository extends JpaRepository<DistributionPlan, String> {
}
