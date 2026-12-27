package com.saho.gmm.vn.sc.service.sc11.impl;

import com.saho.gmm.vn.sc.service.sc11.DataSyncLogService;
import com.saho.gmm.vn.sc.repository.entity.sc11.DataSyncLog;
import com.saho.gmm.vn.sc.repository.sc11.DataSyncLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DataSyncLogServiceImpl implements DataSyncLogService {

    private final DataSyncLogRepository dataSyncLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DataSyncLog> findAll() {
        return dataSyncLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DataSyncLog> findById(String id) {
        return dataSyncLogRepository.findById(id);
    }

    @Override
    public DataSyncLog create(DataSyncLog entity) {
        return dataSyncLogRepository.save(entity);
    }

    @Override
    public DataSyncLog update(String id, DataSyncLog entity) {
        return dataSyncLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        dataSyncLogRepository.deleteById(id);
    }
}
