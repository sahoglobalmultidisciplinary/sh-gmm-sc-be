package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.CarrierApiConfigService;
import com.saho.gmm.vn.sc.repository.entity.sc5.CarrierApiConfig;
import com.saho.gmm.vn.sc.repository.sc5.CarrierApiConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CarrierApiConfigServiceImpl implements CarrierApiConfigService {

    private final CarrierApiConfigRepository carrierApiConfigRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CarrierApiConfig> findAll() {
        return carrierApiConfigRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CarrierApiConfig> findById(String id) {
        return carrierApiConfigRepository.findById(id);
    }

    @Override
    public CarrierApiConfig create(CarrierApiConfig entity) {
        return carrierApiConfigRepository.save(entity);
    }

    @Override
    public CarrierApiConfig update(String id, CarrierApiConfig entity) {
        return carrierApiConfigRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        carrierApiConfigRepository.deleteById(id);
    }
}
