package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PoApprovalHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PoApprovalHistoryRepository extends JpaRepository<PoApprovalHistory, String> {
}
