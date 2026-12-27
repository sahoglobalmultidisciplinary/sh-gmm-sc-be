package com.saho.gmm.vn.sc.service.sc11.impl;

import com.saho.gmm.vn.sc.service.sc11.IntegrationSystemService;
import com.saho.gmm.vn.sc.repository.entity.sc11.IntegrationSystem;
import com.saho.gmm.vn.sc.repository.sc11.IntegrationSystemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class IntegrationSystemServiceImpl implements IntegrationSystemService {

    private final IntegrationSystemRepository integrationSystemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<IntegrationSystem> findAll() {
        return integrationSystemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IntegrationSystem> findById(String id) {
        return integrationSystemRepository.findById(id);
    }

    @Override
    public IntegrationSystem create(IntegrationSystem entity) {
        return integrationSystemRepository.save(entity);
    }

    @Override
    public IntegrationSystem update(String id, IntegrationSystem entity) {
        return integrationSystemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        integrationSystemRepository.deleteById(id);
    }
}
