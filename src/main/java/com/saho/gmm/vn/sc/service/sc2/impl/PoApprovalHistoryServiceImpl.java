package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.PoApprovalHistoryService;
import com.saho.gmm.vn.sc.repository.entity.sc2.PoApprovalHistory;
import com.saho.gmm.vn.sc.repository.sc2.PoApprovalHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PoApprovalHistoryServiceImpl implements PoApprovalHistoryService {

    private final PoApprovalHistoryRepository poApprovalHistoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PoApprovalHistory> findAll() {
        return poApprovalHistoryRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PoApprovalHistory> findById(String id) {
        return poApprovalHistoryRepository.findById(id);
    }

    @Override
    public PoApprovalHistory create(PoApprovalHistory entity) {
        return poApprovalHistoryRepository.save(entity);
    }

    @Override
    public PoApprovalHistory update(String id, PoApprovalHistory entity) {
        return poApprovalHistoryRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        poApprovalHistoryRepository.deleteById(id);
    }
}
