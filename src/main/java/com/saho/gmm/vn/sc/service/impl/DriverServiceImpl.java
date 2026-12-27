package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.DriverService;
import com.saho.gmm.vn.sc.repository.entity.Driver;
import com.saho.gmm.vn.sc.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Driver> findAll() {
        return driverRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Driver> findById(String id) {
        return driverRepository.findById(id);
    }

    @Override
    public Driver create(Driver entity) {
        return driverRepository.save(entity);
    }

    @Override
    public Driver update(String id, Driver entity) {
        return driverRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        driverRepository.deleteById(id);
    }
}
