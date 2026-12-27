package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.CollaborationWorkspaceMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollaborationWorkspaceMemberRepository extends JpaRepository<CollaborationWorkspaceMember, String> {
}
