package com.saho.gmm.vn.sc.service.sc11.impl;

import com.saho.gmm.vn.sc.service.sc11.IotThresholdConfigService;
import com.saho.gmm.vn.sc.repository.entity.sc11.IotThresholdConfig;
import com.saho.gmm.vn.sc.repository.sc11.IotThresholdConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class IotThresholdConfigServiceImpl implements IotThresholdConfigService {

    private final IotThresholdConfigRepository iotThresholdConfigRepository;

    @Override
    @Transactional(readOnly = true)
    public List<IotThresholdConfig> findAll() {
        return iotThresholdConfigRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IotThresholdConfig> findById(String id) {
        return iotThresholdConfigRepository.findById(id);
    }

    @Override
    public IotThresholdConfig create(IotThresholdConfig entity) {
        return iotThresholdConfigRepository.save(entity);
    }

    @Override
    public IotThresholdConfig update(String id, IotThresholdConfig entity) {
        return iotThresholdConfigRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        iotThresholdConfigRepository.deleteById(id);
    }
}
