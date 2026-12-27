package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.DemandForecast;

import java.util.List;
import java.util.Optional;

public interface DemandForecastService {

    List<DemandForecast> findAll();

    Optional<DemandForecast> findById(String id);

    DemandForecast create(DemandForecast entity);

    DemandForecast update(String id, DemandForecast entity);

    void deleteById(String id);
}
