package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.VehicleGpsLogService;
import com.saho.gmm.vn.sc.repository.entity.sc5.VehicleGpsLog;
import com.saho.gmm.vn.sc.repository.sc5.VehicleGpsLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleGpsLogServiceImpl implements VehicleGpsLogService {

    private final VehicleGpsLogRepository vehicleGpsLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<VehicleGpsLog> findAll() {
        return vehicleGpsLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<VehicleGpsLog> findById(String id) {
        return vehicleGpsLogRepository.findById(id);
    }

    @Override
    public VehicleGpsLog create(VehicleGpsLog entity) {
        return vehicleGpsLogRepository.save(entity);
    }

    @Override
    public VehicleGpsLog update(String id, VehicleGpsLog entity) {
        return vehicleGpsLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        vehicleGpsLogRepository.deleteById(id);
    }
}
