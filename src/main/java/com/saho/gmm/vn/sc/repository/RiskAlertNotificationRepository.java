package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.RiskAlertNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RiskAlertNotificationRepository extends JpaRepository<RiskAlertNotification, String> {
}
