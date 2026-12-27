package com.saho.gmm.vn.sc.service.sc4;

import com.saho.gmm.vn.sc.repository.entity.sc4.InventoryAuditItem;

import java.util.List;
import java.util.Optional;

public interface InventoryAuditItemService {

    List<InventoryAuditItem> findAll();

    Optional<InventoryAuditItem> findById(String id);

    InventoryAuditItem create(InventoryAuditItem entity);

    InventoryAuditItem update(String id, InventoryAuditItem entity);

    void deleteById(String id);
}
