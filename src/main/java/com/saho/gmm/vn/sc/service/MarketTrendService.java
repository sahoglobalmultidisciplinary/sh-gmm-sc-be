package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.MarketTrend;

import java.util.List;
import java.util.Optional;

public interface MarketTrendService {

    List<MarketTrend> findAll();

    Optional<MarketTrend> findById(String id);

    MarketTrend create(MarketTrend entity);

    MarketTrend update(String id, MarketTrend entity);

    void deleteById(String id);
}
