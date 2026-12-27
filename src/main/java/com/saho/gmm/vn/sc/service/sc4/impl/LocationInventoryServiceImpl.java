package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.LocationInventoryService;
import com.saho.gmm.vn.sc.repository.entity.sc4.LocationInventory;
import com.saho.gmm.vn.sc.repository.sc4.LocationInventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class LocationInventoryServiceImpl implements LocationInventoryService {

    private final LocationInventoryRepository locationInventoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<LocationInventory> findAll() {
        return locationInventoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LocationInventory> findById(String id) {
        return locationInventoryRepository.findById(id);
    }

    @Override
    public LocationInventory create(LocationInventory entity) {
        return locationInventoryRepository.save(entity);
    }

    @Override
    public LocationInventory update(String id, LocationInventory entity) {
        return locationInventoryRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        locationInventoryRepository.deleteById(id);
    }
}
