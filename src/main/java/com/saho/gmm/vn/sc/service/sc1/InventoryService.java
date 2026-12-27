package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.Inventory;

import java.util.List;
import java.util.Optional;

public interface InventoryService {

    List<Inventory> findAll();

    Optional<Inventory> findById(String id);

    Inventory create(Inventory entity);

    Inventory update(String id, Inventory entity);

    void deleteById(String id);
}
