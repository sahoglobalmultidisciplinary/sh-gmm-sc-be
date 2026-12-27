package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.InventoryTransaction;

import java.util.List;
import java.util.Optional;

public interface InventoryTransactionService {

    List<InventoryTransaction> findAll();

    Optional<InventoryTransaction> findById(String id);

    InventoryTransaction create(InventoryTransaction entity);

    InventoryTransaction update(String id, InventoryTransaction entity);

    void deleteById(String id);
}
