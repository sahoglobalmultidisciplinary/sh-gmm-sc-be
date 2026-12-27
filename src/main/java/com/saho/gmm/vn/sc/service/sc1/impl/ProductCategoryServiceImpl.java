package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.ProductCategoryService;
import com.saho.gmm.vn.sc.repository.entity.sc1.ProductCategory;
import com.saho.gmm.vn.sc.repository.sc1.ProductCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductCategoryServiceImpl implements ProductCategoryService {

    private final ProductCategoryRepository productCategoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductCategory> findAll() {
        return productCategoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductCategory> findById(String id) {
        return productCategoryRepository.findById(id);
    }

    @Override
    public ProductCategory create(ProductCategory entity) {
        return productCategoryRepository.save(entity);
    }

    @Override
    public ProductCategory update(String id, ProductCategory entity) {
        return productCategoryRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        productCategoryRepository.deleteById(id);
    }
}
