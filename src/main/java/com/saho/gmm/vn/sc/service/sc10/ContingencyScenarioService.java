package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.ContingencyScenario;

import java.util.List;
import java.util.Optional;

public interface ContingencyScenarioService {

    List<ContingencyScenario> findAll();

    Optional<ContingencyScenario> findById(String id);

    ContingencyScenario create(ContingencyScenario entity);

    ContingencyScenario update(String id, ContingencyScenario entity);

    void deleteById(String id);
}
