package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.RfidBarcodeScanLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RfidBarcodeScanLogRepository extends JpaRepository<RfidBarcodeScanLog, String> {
}
