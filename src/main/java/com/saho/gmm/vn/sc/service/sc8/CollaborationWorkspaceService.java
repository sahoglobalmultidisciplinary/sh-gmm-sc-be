package com.saho.gmm.vn.sc.service.sc8;

import com.saho.gmm.vn.sc.repository.entity.sc8.CollaborationWorkspace;

import java.util.List;
import java.util.Optional;

public interface CollaborationWorkspaceService {

    List<CollaborationWorkspace> findAll();

    Optional<CollaborationWorkspace> findById(String id);

    CollaborationWorkspace create(CollaborationWorkspace entity);

    CollaborationWorkspace update(String id, CollaborationWorkspace entity);

    void deleteById(String id);
}
