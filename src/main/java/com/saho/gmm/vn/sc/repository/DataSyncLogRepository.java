package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DataSyncLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DataSyncLogRepository extends JpaRepository<DataSyncLog, String> {
}
