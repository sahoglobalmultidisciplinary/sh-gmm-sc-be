package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.CollaborationWorkspaceMemberService;
import com.saho.gmm.vn.sc.repository.entity.CollaborationWorkspaceMember;
import com.saho.gmm.vn.sc.repository.CollaborationWorkspaceMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CollaborationWorkspaceMemberServiceImpl implements CollaborationWorkspaceMemberService {

    private final CollaborationWorkspaceMemberRepository collaborationWorkspaceMemberRepository;

    @Override
    @Transactional(readOnly = true)
    public List<CollaborationWorkspaceMember> findAll() {
        return collaborationWorkspaceMemberRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CollaborationWorkspaceMember> findById(String id) {
        return collaborationWorkspaceMemberRepository.findById(id);
    }

    @Override
    public CollaborationWorkspaceMember create(CollaborationWorkspaceMember entity) {
        return collaborationWorkspaceMemberRepository.save(entity);
    }

    @Override
    public CollaborationWorkspaceMember update(String id, CollaborationWorkspaceMember entity) {
        return collaborationWorkspaceMemberRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        collaborationWorkspaceMemberRepository.deleteById(id);
    }
}
