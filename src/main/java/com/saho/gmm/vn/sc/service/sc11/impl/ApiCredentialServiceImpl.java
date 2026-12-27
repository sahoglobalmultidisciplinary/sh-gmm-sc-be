package com.saho.gmm.vn.sc.service.sc11.impl;

import com.saho.gmm.vn.sc.service.sc11.ApiCredentialService;
import com.saho.gmm.vn.sc.repository.entity.sc11.ApiCredential;
import com.saho.gmm.vn.sc.repository.sc11.ApiCredentialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ApiCredentialServiceImpl implements ApiCredentialService {

    private final ApiCredentialRepository apiCredentialRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ApiCredential> findAll() {
        return apiCredentialRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ApiCredential> findById(String id) {
        return apiCredentialRepository.findById(id);
    }

    @Override
    public ApiCredential create(ApiCredential entity) {
        return apiCredentialRepository.save(entity);
    }

    @Override
    public ApiCredential update(String id, ApiCredential entity) {
        return apiCredentialRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        apiCredentialRepository.deleteById(id);
    }
}
