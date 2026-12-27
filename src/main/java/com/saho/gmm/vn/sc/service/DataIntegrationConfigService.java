package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.DataIntegrationConfig;

import java.util.List;
import java.util.Optional;

public interface DataIntegrationConfigService {

    List<DataIntegrationConfig> findAll();

    Optional<DataIntegrationConfig> findById(String id);

    DataIntegrationConfig create(DataIntegrationConfig entity);

    DataIntegrationConfig update(String id, DataIntegrationConfig entity);

    void deleteById(String id);
}
