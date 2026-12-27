package com.saho.gmm.vn.sc.service.sc11.impl;

import com.saho.gmm.vn.sc.service.sc11.IotDeviceService;
import com.saho.gmm.vn.sc.repository.entity.sc11.IotDevice;
import com.saho.gmm.vn.sc.repository.sc11.IotDeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class IotDeviceServiceImpl implements IotDeviceService {

    private final IotDeviceRepository iotDeviceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<IotDevice> findAll() {
        return iotDeviceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IotDevice> findById(String id) {
        return iotDeviceRepository.findById(id);
    }

    @Override
    public IotDevice create(IotDevice entity) {
        return iotDeviceRepository.save(entity);
    }

    @Override
    public IotDevice update(String id, IotDevice entity) {
        return iotDeviceRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        iotDeviceRepository.deleteById(id);
    }
}
