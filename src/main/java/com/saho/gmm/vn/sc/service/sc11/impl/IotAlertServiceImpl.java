package com.saho.gmm.vn.sc.service.sc11.impl;

import com.saho.gmm.vn.sc.service.sc11.IotAlertService;
import com.saho.gmm.vn.sc.repository.entity.sc11.IotAlert;
import com.saho.gmm.vn.sc.repository.sc11.IotAlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class IotAlertServiceImpl implements IotAlertService {

    private final IotAlertRepository iotAlertRepository;

    @Override
    @Transactional(readOnly = true)
    public List<IotAlert> findAll() {
        return iotAlertRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IotAlert> findById(String id) {
        return iotAlertRepository.findById(id);
    }

    @Override
    public IotAlert create(IotAlert entity) {
        return iotAlertRepository.save(entity);
    }

    @Override
    public IotAlert update(String id, IotAlert entity) {
        return iotAlertRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        iotAlertRepository.deleteById(id);
    }
}
