package com.saho.gmm.vn.sc.service.sc4.impl;

import com.saho.gmm.vn.sc.service.sc4.InventoryAuditSessionService;
import com.saho.gmm.vn.sc.repository.entity.sc4.InventoryAuditSession;
import com.saho.gmm.vn.sc.repository.sc4.InventoryAuditSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryAuditSessionServiceImpl implements InventoryAuditSessionService {

    private final InventoryAuditSessionRepository inventoryAuditSessionRepository;

    @Override
    @Transactional(readOnly = true)
    public List<InventoryAuditSession> findAll() {
        return inventoryAuditSessionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InventoryAuditSession> findById(String id) {
        return inventoryAuditSessionRepository.findById(id);
    }

    @Override
    public InventoryAuditSession create(InventoryAuditSession entity) {
        return inventoryAuditSessionRepository.save(entity);
    }

    @Override
    public InventoryAuditSession update(String id, InventoryAuditSession entity) {
        return inventoryAuditSessionRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        inventoryAuditSessionRepository.deleteById(id);
    }
}
