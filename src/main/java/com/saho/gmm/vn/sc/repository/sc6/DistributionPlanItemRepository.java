package com.saho.gmm.vn.sc.repository.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.DistributionPlanItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistributionPlanItemRepository extends JpaRepository<DistributionPlanItem, String> {
}
