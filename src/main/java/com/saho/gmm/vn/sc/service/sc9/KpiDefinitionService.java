package com.saho.gmm.vn.sc.service.sc9;

import com.saho.gmm.vn.sc.repository.entity.sc9.KpiDefinition;

import java.util.List;
import java.util.Optional;

public interface KpiDefinitionService {

    List<KpiDefinition> findAll();

    Optional<KpiDefinition> findById(String id);

    KpiDefinition create(KpiDefinition entity);

    KpiDefinition update(String id, KpiDefinition entity);

    void deleteById(String id);
}
