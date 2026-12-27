package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.DataSyncConfig;

import java.util.List;
import java.util.Optional;

public interface DataSyncConfigService {

    List<DataSyncConfig> findAll();

    Optional<DataSyncConfig> findById(String id);

    DataSyncConfig create(DataSyncConfig entity);

    DataSyncConfig update(String id, DataSyncConfig entity);

    void deleteById(String id);
}
