package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ApiEndpointService;
import com.saho.gmm.vn.sc.repository.entity.ApiEndpoint;
import com.saho.gmm.vn.sc.repository.ApiEndpointRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ApiEndpointServiceImpl implements ApiEndpointService {

    private final ApiEndpointRepository apiEndpointRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ApiEndpoint> findAll() {
        return apiEndpointRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ApiEndpoint> findById(String id) {
        return apiEndpointRepository.findById(id);
    }

    @Override
    public ApiEndpoint create(ApiEndpoint entity) {
        return apiEndpointRepository.save(entity);
    }

    @Override
    public ApiEndpoint update(String id, ApiEndpoint entity) {
        return apiEndpointRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        apiEndpointRepository.deleteById(id);
    }
}
