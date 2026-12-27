package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.InventoryTransactionService;
import com.saho.gmm.vn.sc.repository.entity.InventoryTransaction;
import com.saho.gmm.vn.sc.repository.InventoryTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryTransactionServiceImpl implements InventoryTransactionService {

    private final InventoryTransactionRepository inventoryTransactionRepository;

    @Override
    @Transactional(readOnly = true)
    public List<InventoryTransaction> findAll() {
        return inventoryTransactionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InventoryTransaction> findById(String id) {
        return inventoryTransactionRepository.findById(id);
    }

    @Override
    public InventoryTransaction create(InventoryTransaction entity) {
        return inventoryTransactionRepository.save(entity);
    }

    @Override
    public InventoryTransaction update(String id, InventoryTransaction entity) {
        return inventoryTransactionRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        inventoryTransactionRepository.deleteById(id);
    }
}
