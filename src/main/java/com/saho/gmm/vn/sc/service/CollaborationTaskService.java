package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.CollaborationTask;

import java.util.List;
import java.util.Optional;

public interface CollaborationTaskService {

    List<CollaborationTask> findAll();

    Optional<CollaborationTask> findById(String id);

    CollaborationTask create(CollaborationTask entity);

    CollaborationTask update(String id, CollaborationTask entity);

    void deleteById(String id);
}
