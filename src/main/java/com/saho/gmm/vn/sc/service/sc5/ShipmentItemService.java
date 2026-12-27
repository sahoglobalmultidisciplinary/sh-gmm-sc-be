package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.ShipmentItem;

import java.util.List;
import java.util.Optional;

public interface ShipmentItemService {

    List<ShipmentItem> findAll();

    Optional<ShipmentItem> findById(String id);

    ShipmentItem create(ShipmentItem entity);

    ShipmentItem update(String id, ShipmentItem entity);

    void deleteById(String id);
}
