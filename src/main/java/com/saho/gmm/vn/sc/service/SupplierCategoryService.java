package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SupplierCategory;

import java.util.List;
import java.util.Optional;

public interface SupplierCategoryService {

    List<SupplierCategory> findAll();

    Optional<SupplierCategory> findById(String id);

    SupplierCategory create(SupplierCategory entity);

    SupplierCategory update(String id, SupplierCategory entity);

    void deleteById(String id);
}
