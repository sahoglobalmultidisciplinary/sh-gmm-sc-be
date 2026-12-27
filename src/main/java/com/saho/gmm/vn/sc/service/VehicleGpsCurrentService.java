package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.VehicleGpsCurrent;

import java.util.List;
import java.util.Optional;

public interface VehicleGpsCurrentService {

    List<VehicleGpsCurrent> findAll();

    Optional<VehicleGpsCurrent> findById(String id);

    VehicleGpsCurrent create(VehicleGpsCurrent entity);

    VehicleGpsCurrent update(String id, VehicleGpsCurrent entity);

    void deleteById(String id);
}
