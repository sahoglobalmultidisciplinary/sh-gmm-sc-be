package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.ProductionStage;

import java.util.List;
import java.util.Optional;

public interface ProductionStageService {

    List<ProductionStage> findAll();

    Optional<ProductionStage> findById(String id);

    ProductionStage create(ProductionStage entity);

    ProductionStage update(String id, ProductionStage entity);

    void deleteById(String id);
}
