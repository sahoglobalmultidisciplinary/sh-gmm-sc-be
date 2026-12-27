package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.OrderSyncLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderSyncLogRepository extends JpaRepository<OrderSyncLog, String> {
}
