package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.CarrierService;
import com.saho.gmm.vn.sc.repository.entity.sc5.Carrier;
import com.saho.gmm.vn.sc.repository.sc5.CarrierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CarrierServiceImpl implements CarrierService {

    private final CarrierRepository carrierRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Carrier> findAll() {
        return carrierRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Carrier> findById(String id) {
        return carrierRepository.findById(id);
    }

    @Override
    public Carrier create(Carrier entity) {
        return carrierRepository.save(entity);
    }

    @Override
    public Carrier update(String id, Carrier entity) {
        return carrierRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        carrierRepository.deleteById(id);
    }
}
