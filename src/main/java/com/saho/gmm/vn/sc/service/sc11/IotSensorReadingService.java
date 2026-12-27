package com.saho.gmm.vn.sc.service.sc11;

import com.saho.gmm.vn.sc.repository.entity.sc11.IotSensorReading;

import java.util.List;
import java.util.Optional;

public interface IotSensorReadingService {

    List<IotSensorReading> findAll();

    Optional<IotSensorReading> findById(String id);

    IotSensorReading create(IotSensorReading entity);

    IotSensorReading update(String id, IotSensorReading entity);

    void deleteById(String id);
}
