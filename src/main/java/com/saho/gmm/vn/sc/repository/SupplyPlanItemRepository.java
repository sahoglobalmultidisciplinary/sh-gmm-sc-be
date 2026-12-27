package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.SupplyPlanItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplyPlanItemRepository extends JpaRepository<SupplyPlanItem, String> {
}
