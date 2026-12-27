package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Inventory;

import java.util.List;
import java.util.Optional;

public interface InventoryService {

    List<Inventory> findAll();

    Optional<Inventory> findById(String id);

    Inventory create(Inventory entity);

    Inventory update(String id, Inventory entity);

    void deleteById(String id);
}
