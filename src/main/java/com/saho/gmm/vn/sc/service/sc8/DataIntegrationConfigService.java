package com.saho.gmm.vn.sc.service.sc8;

import com.saho.gmm.vn.sc.repository.entity.sc8.DataIntegrationConfig;

import java.util.List;
import java.util.Optional;

public interface DataIntegrationConfigService {

    List<DataIntegrationConfig> findAll();

    Optional<DataIntegrationConfig> findById(String id);

    DataIntegrationConfig create(DataIntegrationConfig entity);

    DataIntegrationConfig update(String id, DataIntegrationConfig entity);

    void deleteById(String id);
}
