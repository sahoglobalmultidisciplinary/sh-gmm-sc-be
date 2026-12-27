package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.ShipmentStatusLog;

import java.util.List;
import java.util.Optional;

public interface ShipmentStatusLogService {

    List<ShipmentStatusLog> findAll();

    Optional<ShipmentStatusLog> findById(String id);

    ShipmentStatusLog create(ShipmentStatusLog entity);

    ShipmentStatusLog update(String id, ShipmentStatusLog entity);

    void deleteById(String id);
}
