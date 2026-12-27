package com.saho.gmm.vn.sc.service.sc8;

import com.saho.gmm.vn.sc.repository.entity.sc8.CollaborationWorkspaceMember;

import java.util.List;
import java.util.Optional;

public interface CollaborationWorkspaceMemberService {

    List<CollaborationWorkspaceMember> findAll();

    Optional<CollaborationWorkspaceMember> findById(String id);

    CollaborationWorkspaceMember create(CollaborationWorkspaceMember entity);

    CollaborationWorkspaceMember update(String id, CollaborationWorkspaceMember entity);

    void deleteById(String id);
}
