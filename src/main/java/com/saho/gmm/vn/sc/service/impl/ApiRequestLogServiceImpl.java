package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ApiRequestLogService;
import com.saho.gmm.vn.sc.repository.entity.ApiRequestLog;
import com.saho.gmm.vn.sc.repository.ApiRequestLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ApiRequestLogServiceImpl implements ApiRequestLogService {

    private final ApiRequestLogRepository apiRequestLogRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ApiRequestLog> findAll() {
        return apiRequestLogRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ApiRequestLog> findById(String id) {
        return apiRequestLogRepository.findById(id);
    }

    @Override
    public ApiRequestLog create(ApiRequestLog entity) {
        return apiRequestLogRepository.save(entity);
    }

    @Override
    public ApiRequestLog update(String id, ApiRequestLog entity) {
        return apiRequestLogRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        apiRequestLogRepository.deleteById(id);
    }
}
