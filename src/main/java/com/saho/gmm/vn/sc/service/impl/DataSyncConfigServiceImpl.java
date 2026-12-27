package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.DataSyncConfigService;
import com.saho.gmm.vn.sc.repository.entity.DataSyncConfig;
import com.saho.gmm.vn.sc.repository.DataSyncConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DataSyncConfigServiceImpl implements DataSyncConfigService {

    private final DataSyncConfigRepository dataSyncConfigRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DataSyncConfig> findAll() {
        return dataSyncConfigRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DataSyncConfig> findById(String id) {
        return dataSyncConfigRepository.findById(id);
    }

    @Override
    public DataSyncConfig create(DataSyncConfig entity) {
        return dataSyncConfigRepository.save(entity);
    }

    @Override
    public DataSyncConfig update(String id, DataSyncConfig entity) {
        return dataSyncConfigRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        dataSyncConfigRepository.deleteById(id);
    }
}
