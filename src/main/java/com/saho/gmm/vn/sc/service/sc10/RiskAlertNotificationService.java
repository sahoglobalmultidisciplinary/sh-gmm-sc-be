package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.RiskAlertNotification;

import java.util.List;
import java.util.Optional;

public interface RiskAlertNotificationService {

    List<RiskAlertNotification> findAll();

    Optional<RiskAlertNotification> findById(String id);

    RiskAlertNotification create(RiskAlertNotification entity);

    RiskAlertNotification update(String id, RiskAlertNotification entity);

    void deleteById(String id);
}
