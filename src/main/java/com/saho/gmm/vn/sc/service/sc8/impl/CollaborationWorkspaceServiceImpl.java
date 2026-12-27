package com.saho.gmm.vn.sc.service.sc8.impl;

import com.saho.gmm.vn.sc.service.sc8.CollaborationWorkspaceService;
import com.saho.gmm.vn.sc.repository.entity.sc8.CollaborationWorkspace;
import com.saho.gmm.vn.sc.repository.sc8.CollaborationWorkspaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CollaborationWorkspaceServiceImpl implements CollaborationWorkspaceService {

    private final CollaborationWorkspaceRepository collaborationWorkspaceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CollaborationWorkspace> findAll() {
        return collaborationWorkspaceRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CollaborationWorkspace> findById(String id) {
        return collaborationWorkspaceRepository.findById(id);
    }

    @Override
    public CollaborationWorkspace create(CollaborationWorkspace entity) {
        return collaborationWorkspaceRepository.save(entity);
    }

    @Override
    public CollaborationWorkspace update(String id, CollaborationWorkspace entity) {
        return collaborationWorkspaceRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        collaborationWorkspaceRepository.deleteById(id);
    }
}
