package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.VehicleService;
import com.saho.gmm.vn.sc.repository.entity.sc5.Vehicle;
import com.saho.gmm.vn.sc.repository.sc5.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Vehicle> findById(String id) {
        return vehicleRepository.findById(id);
    }

    @Override
    public Vehicle create(Vehicle entity) {
        return vehicleRepository.save(entity);
    }

    @Override
    public Vehicle update(String id, Vehicle entity) {
        return vehicleRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        vehicleRepository.deleteById(id);
    }
}
