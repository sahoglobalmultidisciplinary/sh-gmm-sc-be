package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.DistributionChannel;

import java.util.List;
import java.util.Optional;

public interface DistributionChannelService {

    List<DistributionChannel> findAll();

    Optional<DistributionChannel> findById(String id);

    DistributionChannel create(DistributionChannel entity);

    DistributionChannel update(String id, DistributionChannel entity);

    void deleteById(String id);
}
