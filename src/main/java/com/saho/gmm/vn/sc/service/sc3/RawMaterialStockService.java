package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.RawMaterialStock;

import java.util.List;
import java.util.Optional;

public interface RawMaterialStockService {

    List<RawMaterialStock> findAll();

    Optional<RawMaterialStock> findById(String id);

    RawMaterialStock create(RawMaterialStock entity);

    RawMaterialStock update(String id, RawMaterialStock entity);

    void deleteById(String id);
}
