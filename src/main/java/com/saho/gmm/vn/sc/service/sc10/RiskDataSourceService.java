package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.RiskDataSource;

import java.util.List;
import java.util.Optional;

public interface RiskDataSourceService {

    List<RiskDataSource> findAll();

    Optional<RiskDataSource> findById(String id);

    RiskDataSource create(RiskDataSource entity);

    RiskDataSource update(String id, RiskDataSource entity);

    void deleteById(String id);
}
