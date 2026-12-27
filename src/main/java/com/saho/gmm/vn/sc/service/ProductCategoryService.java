package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ProductCategory;

import java.util.List;
import java.util.Optional;

public interface ProductCategoryService {

    List<ProductCategory> findAll();

    Optional<ProductCategory> findById(String id);

    ProductCategory create(ProductCategory entity);

    ProductCategory update(String id, ProductCategory entity);

    void deleteById(String id);
}
