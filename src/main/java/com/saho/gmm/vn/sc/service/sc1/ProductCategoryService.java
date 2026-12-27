package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.ProductCategory;

import java.util.List;
import java.util.Optional;

public interface ProductCategoryService {

    List<ProductCategory> findAll();

    Optional<ProductCategory> findById(String id);

    ProductCategory create(ProductCategory entity);

    ProductCategory update(String id, ProductCategory entity);

    void deleteById(String id);
}
