package com.saho.gmm.vn.sc.service.sc8.impl;

import com.saho.gmm.vn.sc.service.sc8.DataIntegrationConfigService;
import com.saho.gmm.vn.sc.repository.entity.sc8.DataIntegrationConfig;
import com.saho.gmm.vn.sc.repository.sc8.DataIntegrationConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DataIntegrationConfigServiceImpl implements DataIntegrationConfigService {

    private final DataIntegrationConfigRepository dataIntegrationConfigRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DataIntegrationConfig> findAll() {
        return dataIntegrationConfigRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DataIntegrationConfig> findById(String id) {
        return dataIntegrationConfigRepository.findById(id);
    }

    @Override
    public DataIntegrationConfig create(DataIntegrationConfig entity) {
        return dataIntegrationConfigRepository.save(entity);
    }

    @Override
    public DataIntegrationConfig update(String id, DataIntegrationConfig entity) {
        return dataIntegrationConfigRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        dataIntegrationConfigRepository.deleteById(id);
    }
}
