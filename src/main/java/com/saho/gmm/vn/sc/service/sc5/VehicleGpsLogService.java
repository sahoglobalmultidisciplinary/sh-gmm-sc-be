package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.VehicleGpsLog;

import java.util.List;
import java.util.Optional;

public interface VehicleGpsLogService {

    List<VehicleGpsLog> findAll();

    Optional<VehicleGpsLog> findById(String id);

    VehicleGpsLog create(VehicleGpsLog entity);

    VehicleGpsLog update(String id, VehicleGpsLog entity);

    void deleteById(String id);
}
