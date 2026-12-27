package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DistributionPlanItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistributionPlanItemRepository extends JpaRepository<DistributionPlanItem, String> {
}
