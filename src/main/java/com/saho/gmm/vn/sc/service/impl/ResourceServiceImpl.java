package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.ResourceService;
import com.saho.gmm.vn.sc.repository.entity.Resource;
import com.saho.gmm.vn.sc.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ResourceServiceImpl implements ResourceService {

    private final ResourceRepository resourceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Resource> findAll() {
        return resourceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Resource> findById(String id) {
        return resourceRepository.findById(id);
    }

    @Override
    public Resource create(Resource entity) {
        return resourceRepository.save(entity);
    }

    @Override
    public Resource update(String id, Resource entity) {
        return resourceRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        resourceRepository.deleteById(id);
    }
}
