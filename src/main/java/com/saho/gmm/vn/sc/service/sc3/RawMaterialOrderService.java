package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.RawMaterialOrder;

import java.util.List;
import java.util.Optional;

public interface RawMaterialOrderService {

    List<RawMaterialOrder> findAll();

    Optional<RawMaterialOrder> findById(String id);

    RawMaterialOrder create(RawMaterialOrder entity);

    RawMaterialOrder update(String id, RawMaterialOrder entity);

    void deleteById(String id);
}
