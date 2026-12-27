package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.CollaborationTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollaborationTaskRepository extends JpaRepository<CollaborationTask, String> {
}
