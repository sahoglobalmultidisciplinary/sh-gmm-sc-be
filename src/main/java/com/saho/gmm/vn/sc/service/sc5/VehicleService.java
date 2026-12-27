package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.Vehicle;

import java.util.List;
import java.util.Optional;

public interface VehicleService {

    List<Vehicle> findAll();

    Optional<Vehicle> findById(String id);

    Vehicle create(Vehicle entity);

    Vehicle update(String id, Vehicle entity);

    void deleteById(String id);
}
