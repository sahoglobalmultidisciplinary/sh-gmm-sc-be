package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.CollaborationWorkspaceMember;

import java.util.List;
import java.util.Optional;

public interface CollaborationWorkspaceMemberService {

    List<CollaborationWorkspaceMember> findAll();

    Optional<CollaborationWorkspaceMember> findById(String id);

    CollaborationWorkspaceMember create(CollaborationWorkspaceMember entity);

    CollaborationWorkspaceMember update(String id, CollaborationWorkspaceMember entity);

    void deleteById(String id);
}
