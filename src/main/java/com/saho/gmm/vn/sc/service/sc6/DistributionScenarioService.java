package com.saho.gmm.vn.sc.service.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.DistributionScenario;

import java.util.List;
import java.util.Optional;

public interface DistributionScenarioService {

    List<DistributionScenario> findAll();

    Optional<DistributionScenario> findById(String id);

    DistributionScenario create(DistributionScenario entity);

    DistributionScenario update(String id, DistributionScenario entity);

    void deleteById(String id);
}
