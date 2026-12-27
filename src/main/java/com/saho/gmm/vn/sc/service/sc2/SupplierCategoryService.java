package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.SupplierCategory;

import java.util.List;
import java.util.Optional;

public interface SupplierCategoryService {

    List<SupplierCategory> findAll();

    Optional<SupplierCategory> findById(String id);

    SupplierCategory create(SupplierCategory entity);

    SupplierCategory update(String id, SupplierCategory entity);

    void deleteById(String id);
}
