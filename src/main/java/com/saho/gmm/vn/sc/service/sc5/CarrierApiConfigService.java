package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.CarrierApiConfig;

import java.util.List;
import java.util.Optional;

public interface CarrierApiConfigService {

    List<CarrierApiConfig> findAll();

    Optional<CarrierApiConfig> findById(String id);

    CarrierApiConfig create(CarrierApiConfig entity);

    CarrierApiConfig update(String id, CarrierApiConfig entity);

    void deleteById(String id);
}
