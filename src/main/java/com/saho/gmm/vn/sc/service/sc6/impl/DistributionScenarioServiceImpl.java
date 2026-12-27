package com.saho.gmm.vn.sc.service.sc6.impl;

import com.saho.gmm.vn.sc.service.sc6.DistributionScenarioService;
import com.saho.gmm.vn.sc.repository.entity.sc6.DistributionScenario;
import com.saho.gmm.vn.sc.repository.sc6.DistributionScenarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DistributionScenarioServiceImpl implements DistributionScenarioService {

    private final DistributionScenarioRepository distributionScenarioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DistributionScenario> findAll() {
        return distributionScenarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DistributionScenario> findById(String id) {
        return distributionScenarioRepository.findById(id);
    }

    @Override
    public DistributionScenario create(DistributionScenario entity) {
        return distributionScenarioRepository.save(entity);
    }

    @Override
    public DistributionScenario update(String id, DistributionScenario entity) {
        return distributionScenarioRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        distributionScenarioRepository.deleteById(id);
    }
}
