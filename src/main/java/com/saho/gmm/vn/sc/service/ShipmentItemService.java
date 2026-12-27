package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ShipmentItem;

import java.util.List;
import java.util.Optional;

public interface ShipmentItemService {

    List<ShipmentItem> findAll();

    Optional<ShipmentItem> findById(String id);

    ShipmentItem create(ShipmentItem entity);

    ShipmentItem update(String id, ShipmentItem entity);

    void deleteById(String id);
}
