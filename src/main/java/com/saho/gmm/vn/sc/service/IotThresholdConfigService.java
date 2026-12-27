package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.IotThresholdConfig;

import java.util.List;
import java.util.Optional;

public interface IotThresholdConfigService {

    List<IotThresholdConfig> findAll();

    Optional<IotThresholdConfig> findById(String id);

    IotThresholdConfig create(IotThresholdConfig entity);

    IotThresholdConfig update(String id, IotThresholdConfig entity);

    void deleteById(String id);
}
