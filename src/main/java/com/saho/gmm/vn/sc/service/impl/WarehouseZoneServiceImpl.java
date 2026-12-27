package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.WarehouseZoneService;
import com.saho.gmm.vn.sc.repository.entity.WarehouseZone;
import com.saho.gmm.vn.sc.repository.WarehouseZoneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class WarehouseZoneServiceImpl implements WarehouseZoneService {

    private final WarehouseZoneRepository warehouseZoneRepository;

    @Override
    @Transactional(readOnly = true)
    public List<WarehouseZone> findAll() {
        return warehouseZoneRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WarehouseZone> findById(String id) {
        return warehouseZoneRepository.findById(id);
    }

    @Override
    public WarehouseZone create(WarehouseZone entity) {
        return warehouseZoneRepository.save(entity);
    }

    @Override
    public WarehouseZone update(String id, WarehouseZone entity) {
        return warehouseZoneRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        warehouseZoneRepository.deleteById(id);
    }
}
