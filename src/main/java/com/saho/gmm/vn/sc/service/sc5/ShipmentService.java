package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.Shipment;

import java.util.List;
import java.util.Optional;

public interface ShipmentService {

    List<Shipment> findAll();

    Optional<Shipment> findById(String id);

    Shipment create(Shipment entity);

    Shipment update(String id, Shipment entity);

    void deleteById(String id);
}
