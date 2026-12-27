package com.saho.gmm.vn.sc.service.sc10.impl;

import com.saho.gmm.vn.sc.service.sc10.ContingencyScenarioService;
import com.saho.gmm.vn.sc.repository.entity.sc10.ContingencyScenario;
import com.saho.gmm.vn.sc.repository.sc10.ContingencyScenarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ContingencyScenarioServiceImpl implements ContingencyScenarioService {

    private final ContingencyScenarioRepository contingencyScenarioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ContingencyScenario> findAll() {
        return contingencyScenarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ContingencyScenario> findById(String id) {
        return contingencyScenarioRepository.findById(id);
    }

    @Override
    public ContingencyScenario create(ContingencyScenario entity) {
        return contingencyScenarioRepository.save(entity);
    }

    @Override
    public ContingencyScenario update(String id, ContingencyScenario entity) {
        return contingencyScenarioRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        contingencyScenarioRepository.deleteById(id);
    }
}
