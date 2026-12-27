package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ProductionPlanItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductionPlanItemRepository extends JpaRepository<ProductionPlanItem, String> {
}
