package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.WarehouseLocation;

import java.util.List;
import java.util.Optional;

public interface WarehouseLocationService {

    List<WarehouseLocation> findAll();

    Optional<WarehouseLocation> findById(String id);

    WarehouseLocation create(WarehouseLocation entity);

    WarehouseLocation update(String id, WarehouseLocation entity);

    void deleteById(String id);
}
