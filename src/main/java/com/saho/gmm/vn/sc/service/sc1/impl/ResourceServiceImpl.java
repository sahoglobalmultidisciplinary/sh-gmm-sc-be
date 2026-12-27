package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.ResourceService;
import com.saho.gmm.vn.sc.repository.entity.sc1.Resource;
import com.saho.gmm.vn.sc.repository.sc1.ResourceRepository;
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
