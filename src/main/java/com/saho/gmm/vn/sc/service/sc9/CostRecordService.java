package com.saho.gmm.vn.sc.service.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.CostRecord;

import java.util.List;
import java.util.Optional;

public interface CostRecordService {

    List<CostRecord> findAll();

    Optional<CostRecord> findById(String id);

    CostRecord create(CostRecord entity);

    CostRecord update(String id, CostRecord entity);

    void deleteById(String id);
}
