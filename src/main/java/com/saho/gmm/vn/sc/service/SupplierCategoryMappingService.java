package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SupplierCategoryMapping;

import java.util.List;
import java.util.Optional;

public interface SupplierCategoryMappingService {

    List<SupplierCategoryMapping> findAll();

    Optional<SupplierCategoryMapping> findById(String id);

    SupplierCategoryMapping create(SupplierCategoryMapping entity);

    SupplierCategoryMapping update(String id, SupplierCategoryMapping entity);

    void deleteById(String id);
}
