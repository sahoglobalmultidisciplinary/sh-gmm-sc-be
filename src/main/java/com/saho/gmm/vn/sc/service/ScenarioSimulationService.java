package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ScenarioSimulation;

import java.util.List;
import java.util.Optional;

public interface ScenarioSimulationService {

    List<ScenarioSimulation> findAll();

    Optional<ScenarioSimulation> findById(String id);

    ScenarioSimulation create(ScenarioSimulation entity);

    ScenarioSimulation update(String id, ScenarioSimulation entity);

    void deleteById(String id);
}
