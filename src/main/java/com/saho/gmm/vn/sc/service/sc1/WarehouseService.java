package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.Warehouse;

import java.util.List;
import java.util.Optional;

public interface WarehouseService {

    List<Warehouse> findAll();

    Optional<Warehouse> findById(String id);

    Warehouse create(Warehouse entity);

    Warehouse update(String id, Warehouse entity);

    void deleteById(String id);
}
