package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ScenarioSimulationService;
import com.saho.gmm.vn.sc.repository.entity.ScenarioSimulation;
import com.saho.gmm.vn.sc.repository.ScenarioSimulationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ScenarioSimulationServiceImpl implements ScenarioSimulationService {

    private final ScenarioSimulationRepository scenarioSimulationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ScenarioSimulation> findAll() {
        return scenarioSimulationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ScenarioSimulation> findById(String id) {
        return scenarioSimulationRepository.findById(id);
    }

    @Override
    public ScenarioSimulation create(ScenarioSimulation entity) {
        return scenarioSimulationRepository.save(entity);
    }

    @Override
    public ScenarioSimulation update(String id, ScenarioSimulation entity) {
        return scenarioSimulationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        scenarioSimulationRepository.deleteById(id);
    }
}
