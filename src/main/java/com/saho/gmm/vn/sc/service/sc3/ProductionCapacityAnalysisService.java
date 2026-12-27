package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.ProductionCapacityAnalysis;

import java.util.List;
import java.util.Optional;

public interface ProductionCapacityAnalysisService {

    List<ProductionCapacityAnalysis> findAll();

    Optional<ProductionCapacityAnalysis> findById(String id);

    ProductionCapacityAnalysis create(ProductionCapacityAnalysis entity);

    ProductionCapacityAnalysis update(String id, ProductionCapacityAnalysis entity);

    void deleteById(String id);
}
