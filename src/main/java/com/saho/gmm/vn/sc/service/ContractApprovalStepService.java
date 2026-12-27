package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ContractApprovalStep;

import java.util.List;
import java.util.Optional;

public interface ContractApprovalStepService {

    List<ContractApprovalStep> findAll();

    Optional<ContractApprovalStep> findById(String id);

    ContractApprovalStep create(ContractApprovalStep entity);

    ContractApprovalStep update(String id, ContractApprovalStep entity);

    void deleteById(String id);
}
