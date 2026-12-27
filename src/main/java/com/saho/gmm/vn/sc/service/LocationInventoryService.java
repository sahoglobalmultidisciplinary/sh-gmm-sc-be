package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.LocationInventory;

import java.util.List;
import java.util.Optional;

public interface LocationInventoryService {

    List<LocationInventory> findAll();

    Optional<LocationInventory> findById(String id);

    LocationInventory create(LocationInventory entity);

    LocationInventory update(String id, LocationInventory entity);

    void deleteById(String id);
}
