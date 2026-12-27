package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.ContractApprovalStep;

import java.util.List;
import java.util.Optional;

public interface ContractApprovalStepService {

    List<ContractApprovalStep> findAll();

    Optional<ContractApprovalStep> findById(String id);

    ContractApprovalStep create(ContractApprovalStep entity);

    ContractApprovalStep update(String id, ContractApprovalStep entity);

    void deleteById(String id);
}
