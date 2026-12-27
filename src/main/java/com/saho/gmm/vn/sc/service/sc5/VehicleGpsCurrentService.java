package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.VehicleGpsCurrent;

import java.util.List;
import java.util.Optional;

public interface VehicleGpsCurrentService {

    List<VehicleGpsCurrent> findAll();

    Optional<VehicleGpsCurrent> findById(String id);

    VehicleGpsCurrent create(VehicleGpsCurrent entity);

    VehicleGpsCurrent update(String id, VehicleGpsCurrent entity);

    void deleteById(String id);
}
