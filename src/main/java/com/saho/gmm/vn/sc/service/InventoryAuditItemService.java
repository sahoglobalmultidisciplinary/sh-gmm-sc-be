package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.InventoryAuditItem;

import java.util.List;
import java.util.Optional;

public interface InventoryAuditItemService {

    List<InventoryAuditItem> findAll();

    Optional<InventoryAuditItem> findById(String id);

    InventoryAuditItem create(InventoryAuditItem entity);

    InventoryAuditItem update(String id, InventoryAuditItem entity);

    void deleteById(String id);
}
