package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ProductionIncident;

import java.util.List;
import java.util.Optional;

public interface ProductionIncidentService {

    List<ProductionIncident> findAll();

    Optional<ProductionIncident> findById(String id);

    ProductionIncident create(ProductionIncident entity);

    ProductionIncident update(String id, ProductionIncident entity);

    void deleteById(String id);
}
