package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PartnerDataSyncLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerDataSyncLogRepository extends JpaRepository<PartnerDataSyncLog, String> {
}
