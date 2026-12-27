package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.SupplierPriceRecord;

import java.util.List;
import java.util.Optional;

public interface SupplierPriceRecordService {

    List<SupplierPriceRecord> findAll();

    Optional<SupplierPriceRecord> findById(String id);

    SupplierPriceRecord create(SupplierPriceRecord entity);

    SupplierPriceRecord update(String id, SupplierPriceRecord entity);

    void deleteById(String id);
}
