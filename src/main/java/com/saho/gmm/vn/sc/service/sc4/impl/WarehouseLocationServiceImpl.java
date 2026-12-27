package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.WarehouseLocationService;
import com.saho.gmm.vn.sc.repository.entity.sc4.WarehouseLocation;
import com.saho.gmm.vn.sc.repository.sc4.WarehouseLocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class WarehouseLocationServiceImpl implements WarehouseLocationService {

    private final WarehouseLocationRepository warehouseLocationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<WarehouseLocation> findAll() {
        return warehouseLocationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WarehouseLocation> findById(String id) {
        return warehouseLocationRepository.findById(id);
    }

    @Override
    public WarehouseLocation create(WarehouseLocation entity) {
        return warehouseLocationRepository.save(entity);
    }

    @Override
    public WarehouseLocation update(String id, WarehouseLocation entity) {
        return warehouseLocationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        warehouseLocationRepository.deleteById(id);
    }
}
