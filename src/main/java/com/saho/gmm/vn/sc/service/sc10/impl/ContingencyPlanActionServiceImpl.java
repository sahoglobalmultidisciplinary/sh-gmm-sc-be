package com.saho.gmm.vn.sc.service.sc10.impl;

import com.saho.gmm.vn.sc.service.sc10.ContingencyPlanActionService;
import com.saho.gmm.vn.sc.repository.entity.sc10.ContingencyPlanAction;
import com.saho.gmm.vn.sc.repository.sc10.ContingencyPlanActionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ContingencyPlanActionServiceImpl implements ContingencyPlanActionService {

    private final ContingencyPlanActionRepository contingencyPlanActionRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ContingencyPlanAction> findAll() {
        return contingencyPlanActionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ContingencyPlanAction> findById(String id) {
        return contingencyPlanActionRepository.findById(id);
    }

    @Override
    public ContingencyPlanAction create(ContingencyPlanAction entity) {
        return contingencyPlanActionRepository.save(entity);
    }

    @Override
    public ContingencyPlanAction update(String id, ContingencyPlanAction entity) {
        return contingencyPlanActionRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        contingencyPlanActionRepository.deleteById(id);
    }
}
