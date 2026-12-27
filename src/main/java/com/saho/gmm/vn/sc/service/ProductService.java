package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    List<Product> findAll();

    Optional<Product> findById(String id);

    Product create(Product entity);

    Product update(String id, Product entity);

    void deleteById(String id);
}
