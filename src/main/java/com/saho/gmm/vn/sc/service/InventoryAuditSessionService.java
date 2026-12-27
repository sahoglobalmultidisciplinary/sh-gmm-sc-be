package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.InventoryAuditSession;

import java.util.List;
import java.util.Optional;

public interface InventoryAuditSessionService {

    List<InventoryAuditSession> findAll();

    Optional<InventoryAuditSession> findById(String id);

    InventoryAuditSession create(InventoryAuditSession entity);

    InventoryAuditSession update(String id, InventoryAuditSession entity);

    void deleteById(String id);
}
