package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.InventoryTransaction;

import java.util.List;
import java.util.Optional;

public interface InventoryTransactionService {

    List<InventoryTransaction> findAll();

    Optional<InventoryTransaction> findById(String id);

    InventoryTransaction create(InventoryTransaction entity);

    InventoryTransaction update(String id, InventoryTransaction entity);

    void deleteById(String id);
}
