package com.saho.gmm.vn.sc.service.sc9.impl;

import com.saho.gmm.vn.sc.service.sc9.KpiDefinitionService;
import com.saho.gmm.vn.sc.repository.entity.sc9.KpiDefinition;
import com.saho.gmm.vn.sc.repository.sc9.KpiDefinitionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class KpiDefinitionServiceImpl implements KpiDefinitionService {

    private final KpiDefinitionRepository kpiDefinitionRepository;

    @Override
    @Transactional(readOnly = true)
    public List<KpiDefinition> findAll() {
        return kpiDefinitionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<KpiDefinition> findById(String id) {
        return kpiDefinitionRepository.findById(id);
    }

    @Override
    public KpiDefinition create(KpiDefinition entity) {
        return kpiDefinitionRepository.save(entity);
    }

    @Override
    public KpiDefinition update(String id, KpiDefinition entity) {
        return kpiDefinitionRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        kpiDefinitionRepository.deleteById(id);
    }
}
