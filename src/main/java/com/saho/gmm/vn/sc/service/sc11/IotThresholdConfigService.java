package com.saho.gmm.vn.sc.service.sc11;

import com.saho.gmm.vn.sc.repository.entity.sc11.IotThresholdConfig;

import java.util.List;
import java.util.Optional;

public interface IotThresholdConfigService {

    List<IotThresholdConfig> findAll();

    Optional<IotThresholdConfig> findById(String id);

    IotThresholdConfig create(IotThresholdConfig entity);

    IotThresholdConfig update(String id, IotThresholdConfig entity);

    void deleteById(String id);
}
