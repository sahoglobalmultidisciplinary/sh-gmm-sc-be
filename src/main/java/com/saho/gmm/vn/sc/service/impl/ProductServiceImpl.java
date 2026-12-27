package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ProductService;
import com.saho.gmm.vn.sc.repository.entity.Product;
import com.saho.gmm.vn.sc.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findById(String id) {
        return productRepository.findById(id);
    }

    @Override
    public Product create(Product entity) {
        return productRepository.save(entity);
    }

    @Override
    public Product update(String id, Product entity) {
        return productRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        productRepository.deleteById(id);
    }
}
