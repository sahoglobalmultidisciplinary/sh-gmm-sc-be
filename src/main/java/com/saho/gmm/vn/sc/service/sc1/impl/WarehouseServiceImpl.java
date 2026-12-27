package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.WarehouseService;
import com.saho.gmm.vn.sc.repository.entity.sc1.Warehouse;
import com.saho.gmm.vn.sc.repository.sc1.WarehouseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Warehouse> findAll() {
        return warehouseRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Warehouse> findById(String id) {
        return warehouseRepository.findById(id);
    }

    @Override
    public Warehouse create(Warehouse entity) {
        return warehouseRepository.save(entity);
    }

    @Override
    public Warehouse update(String id, Warehouse entity) {
        return warehouseRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        warehouseRepository.deleteById(id);
    }
}
