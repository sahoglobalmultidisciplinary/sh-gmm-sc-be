package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.IotSensorReadingService;
import com.saho.gmm.vn.sc.repository.entity.IotSensorReading;
import com.saho.gmm.vn.sc.repository.IotSensorReadingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class IotSensorReadingServiceImpl implements IotSensorReadingService {

    private final IotSensorReadingRepository iotSensorReadingRepository;

    @Override
    @Transactional(readOnly = true)
    public List<IotSensorReading> findAll() {
        return iotSensorReadingRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IotSensorReading> findById(String id) {
        return iotSensorReadingRepository.findById(id);
    }

    @Override
    public IotSensorReading create(IotSensorReading entity) {
        return iotSensorReadingRepository.save(entity);
    }

    @Override
    public IotSensorReading update(String id, IotSensorReading entity) {
        return iotSensorReadingRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        iotSensorReadingRepository.deleteById(id);
    }
}
