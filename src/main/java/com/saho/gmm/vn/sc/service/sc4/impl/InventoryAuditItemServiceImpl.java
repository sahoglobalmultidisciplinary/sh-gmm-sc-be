package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.InventoryAuditItemService;
import com.saho.gmm.vn.sc.repository.entity.sc4.InventoryAuditItem;
import com.saho.gmm.vn.sc.repository.sc4.InventoryAuditItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryAuditItemServiceImpl implements InventoryAuditItemService {

    private final InventoryAuditItemRepository inventoryAuditItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<InventoryAuditItem> findAll() {
        return inventoryAuditItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InventoryAuditItem> findById(String id) {
        return inventoryAuditItemRepository.findById(id);
    }

    @Override
    public InventoryAuditItem create(InventoryAuditItem entity) {
        return inventoryAuditItemRepository.save(entity);
    }

    @Override
    public InventoryAuditItem update(String id, InventoryAuditItem entity) {
        return inventoryAuditItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        inventoryAuditItemRepository.deleteById(id);
    }
}
