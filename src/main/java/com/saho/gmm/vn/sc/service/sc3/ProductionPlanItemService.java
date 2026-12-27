package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.ProductionPlanItem;

import java.util.List;
import java.util.Optional;

public interface ProductionPlanItemService {

    List<ProductionPlanItem> findAll();

    Optional<ProductionPlanItem> findById(String id);

    ProductionPlanItem create(ProductionPlanItem entity);

    ProductionPlanItem update(String id, ProductionPlanItem entity);

    void deleteById(String id);
}
