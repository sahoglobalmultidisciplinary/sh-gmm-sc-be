package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ContractApprovalStep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractApprovalStepRepository extends JpaRepository<ContractApprovalStep, String> {
}
