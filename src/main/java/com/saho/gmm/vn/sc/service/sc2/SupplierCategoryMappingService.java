package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.SupplierCategoryMapping;

import java.util.List;
import java.util.Optional;

public interface SupplierCategoryMappingService {

    List<SupplierCategoryMapping> findAll();

    Optional<SupplierCategoryMapping> findById(String id);

    SupplierCategoryMapping create(SupplierCategoryMapping entity);

    SupplierCategoryMapping update(String id, SupplierCategoryMapping entity);

    void deleteById(String id);
}
