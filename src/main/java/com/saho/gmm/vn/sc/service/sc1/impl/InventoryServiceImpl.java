package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.InventoryService;
import com.saho.gmm.vn.sc.repository.entity.sc1.Inventory;
import com.saho.gmm.vn.sc.repository.sc1.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Inventory> findAll() {
        return inventoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Inventory> findById(String id) {
        return inventoryRepository.findById(id);
    }

    @Override
    public Inventory create(Inventory entity) {
        return inventoryRepository.save(entity);
    }

    @Override
    public Inventory update(String id, Inventory entity) {
        return inventoryRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        inventoryRepository.deleteById(id);
    }
}
