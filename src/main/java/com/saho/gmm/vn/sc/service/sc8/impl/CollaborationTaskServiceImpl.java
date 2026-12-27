package com.saho.gmm.vn.sc.service.sc8.impl;

import com.saho.gmm.vn.sc.service.sc8.CollaborationTaskService;
import com.saho.gmm.vn.sc.repository.entity.sc8.CollaborationTask;
import com.saho.gmm.vn.sc.repository.sc8.CollaborationTaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CollaborationTaskServiceImpl implements CollaborationTaskService {

    private final CollaborationTaskRepository collaborationTaskRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CollaborationTask> findAll() {
        return collaborationTaskRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CollaborationTask> findById(String id) {
        return collaborationTaskRepository.findById(id);
    }

    @Override
    public CollaborationTask create(CollaborationTask entity) {
        return collaborationTaskRepository.save(entity);
    }

    @Override
    public CollaborationTask update(String id, CollaborationTask entity) {
        return collaborationTaskRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        collaborationTaskRepository.deleteById(id);
    }
}
