package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.PoApprovalHistory;

import java.util.List;
import java.util.Optional;

public interface PoApprovalHistoryService {

    List<PoApprovalHistory> findAll();

    Optional<PoApprovalHistory> findById(String id);

    PoApprovalHistory create(PoApprovalHistory entity);

    PoApprovalHistory update(String id, PoApprovalHistory entity);

    void deleteById(String id);
}
