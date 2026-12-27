package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.WarehouseZone;

import java.util.List;
import java.util.Optional;

public interface WarehouseZoneService {

    List<WarehouseZone> findAll();

    Optional<WarehouseZone> findById(String id);

    WarehouseZone create(WarehouseZone entity);

    WarehouseZone update(String id, WarehouseZone entity);

    void deleteById(String id);
}
