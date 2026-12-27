package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.MarketDataSource;

import java.util.List;
import java.util.Optional;

public interface MarketDataSourceService {

    List<MarketDataSource> findAll();

    Optional<MarketDataSource> findById(String id);

    MarketDataSource create(MarketDataSource entity);

    MarketDataSource update(String id, MarketDataSource entity);

    void deleteById(String id);
}
