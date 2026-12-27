package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.ForecastModel;

import java.util.List;
import java.util.Optional;

public interface ForecastModelService {

    List<ForecastModel> findAll();

    Optional<ForecastModel> findById(String id);

    ForecastModel create(ForecastModel entity);

    ForecastModel update(String id, ForecastModel entity);

    void deleteById(String id);
}
