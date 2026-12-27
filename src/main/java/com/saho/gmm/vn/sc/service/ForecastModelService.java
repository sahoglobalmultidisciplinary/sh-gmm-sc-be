package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ForecastModel;

import java.util.List;
import java.util.Optional;

public interface ForecastModelService {

    List<ForecastModel> findAll();

    Optional<ForecastModel> findById(String id);

    ForecastModel create(ForecastModel entity);

    ForecastModel update(String id, ForecastModel entity);

    void deleteById(String id);
}
