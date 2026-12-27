package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ShipmentStatusLog;

import java.util.List;
import java.util.Optional;

public interface ShipmentStatusLogService {

    List<ShipmentStatusLog> findAll();

    Optional<ShipmentStatusLog> findById(String id);

    ShipmentStatusLog create(ShipmentStatusLog entity);

    ShipmentStatusLog update(String id, ShipmentStatusLog entity);

    void deleteById(String id);
}
