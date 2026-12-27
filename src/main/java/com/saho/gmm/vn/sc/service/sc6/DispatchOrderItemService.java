package com.saho.gmm.vn.sc.service.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.DispatchOrderItem;

import java.util.List;
import java.util.Optional;

public interface DispatchOrderItemService {

    List<DispatchOrderItem> findAll();

    Optional<DispatchOrderItem> findById(String id);

    DispatchOrderItem create(DispatchOrderItem entity);

    DispatchOrderItem update(String id, DispatchOrderItem entity);

    void deleteById(String id);
}
