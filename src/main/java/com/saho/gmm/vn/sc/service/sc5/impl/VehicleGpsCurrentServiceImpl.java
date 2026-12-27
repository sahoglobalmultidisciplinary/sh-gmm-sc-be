package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.VehicleGpsCurrentService;
import com.saho.gmm.vn.sc.repository.entity.sc5.VehicleGpsCurrent;
import com.saho.gmm.vn.sc.repository.sc5.VehicleGpsCurrentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleGpsCurrentServiceImpl implements VehicleGpsCurrentService {

    private final VehicleGpsCurrentRepository vehicleGpsCurrentRepository;

    @Override
    @Transactional(readOnly = true)
    public List<VehicleGpsCurrent> findAll() {
        return vehicleGpsCurrentRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<VehicleGpsCurrent> findById(String id) {
        return vehicleGpsCurrentRepository.findById(id);
    }

    @Override
    public VehicleGpsCurrent create(VehicleGpsCurrent entity) {
        return vehicleGpsCurrentRepository.save(entity);
    }

    @Override
    public VehicleGpsCurrent update(String id, VehicleGpsCurrent entity) {
        return vehicleGpsCurrentRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        vehicleGpsCurrentRepository.deleteById(id);
    }
}
