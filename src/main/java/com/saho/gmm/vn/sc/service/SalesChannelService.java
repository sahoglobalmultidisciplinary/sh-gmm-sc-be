package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SalesChannel;

import java.util.List;
import java.util.Optional;

public interface SalesChannelService {

    List<SalesChannel> findAll();

    Optional<SalesChannel> findById(String id);

    SalesChannel create(SalesChannel entity);

    SalesChannel update(String id, SalesChannel entity);

    void deleteById(String id);
}
