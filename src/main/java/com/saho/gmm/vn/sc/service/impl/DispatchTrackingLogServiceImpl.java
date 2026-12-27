package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.DispatchTrackingLogService;
import com.saho.gmm.vn.sc.repository.entity.DispatchTrackingLog;
import com.saho.gmm.vn.sc.repository.DispatchTrackingLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DispatchTrackingLogServiceImpl implements DispatchTrackingLogService {

    private final DispatchTrackingLogRepository dispatchTrackingLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DispatchTrackingLog> findAll() {
        return dispatchTrackingLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DispatchTrackingLog> findById(String id) {
        return dispatchTrackingLogRepository.findById(id);
    }

    @Override
    public DispatchTrackingLog create(DispatchTrackingLog entity) {
        return dispatchTrackingLogRepository.save(entity);
    }

    @Override
    public DispatchTrackingLog update(String id, DispatchTrackingLog entity) {
        return dispatchTrackingLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        dispatchTrackingLogRepository.deleteById(id);
    }
}
