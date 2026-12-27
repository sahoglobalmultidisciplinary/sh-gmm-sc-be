package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.ContractApprovalStepService;
import com.saho.gmm.vn.sc.repository.entity.sc2.ContractApprovalStep;
import com.saho.gmm.vn.sc.repository.sc2.ContractApprovalStepRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ContractApprovalStepServiceImpl implements ContractApprovalStepService {

    private final ContractApprovalStepRepository contractApprovalStepRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ContractApprovalStep> findAll() {
        return contractApprovalStepRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ContractApprovalStep> findById(String id) {
        return contractApprovalStepRepository.findById(id);
    }

    @Override
    public ContractApprovalStep create(ContractApprovalStep entity) {
        return contractApprovalStepRepository.save(entity);
    }

    @Override
    public ContractApprovalStep update(String id, ContractApprovalStep entity) {
        return contractApprovalStepRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        contractApprovalStepRepository.deleteById(id);
    }
}
