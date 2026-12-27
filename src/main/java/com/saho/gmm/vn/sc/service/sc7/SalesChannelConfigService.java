package com.saho.gmm.vn.sc.service.sc7;

import com.saho.gmm.vn.sc.repository.entity.sc7.SalesChannelConfig;

import java.util.List;
import java.util.Optional;

public interface SalesChannelConfigService {

    List<SalesChannelConfig> findAll();

    Optional<SalesChannelConfig> findById(String id);

    SalesChannelConfig create(SalesChannelConfig entity);

    SalesChannelConfig update(String id, SalesChannelConfig entity);

    void deleteById(String id);
}
