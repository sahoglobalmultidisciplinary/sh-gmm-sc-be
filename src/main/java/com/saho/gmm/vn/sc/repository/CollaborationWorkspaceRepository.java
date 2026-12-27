package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.CollaborationWorkspace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollaborationWorkspaceRepository extends JpaRepository<CollaborationWorkspace, String> {
}
