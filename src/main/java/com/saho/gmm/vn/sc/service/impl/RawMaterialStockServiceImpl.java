package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.RawMaterialStockService;
import com.saho.gmm.vn.sc.repository.entity.RawMaterialStock;
import com.saho.gmm.vn.sc.repository.RawMaterialStockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RawMaterialStockServiceImpl implements RawMaterialStockService {

    private final RawMaterialStockRepository rawMaterialStockRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RawMaterialStock> findAll() {
        return rawMaterialStockRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RawMaterialStock> findById(String id) {
        return rawMaterialStockRepository.findById(id);
    }

    @Override
    public RawMaterialStock create(RawMaterialStock entity) {
        return rawMaterialStockRepository.save(entity);
    }

    @Override
    public RawMaterialStock update(String id, RawMaterialStock entity) {
        return rawMaterialStockRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        rawMaterialStockRepository.deleteById(id);
    }
}
