package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.RiskMonitoringEvent;

import java.util.List;
import java.util.Optional;

public interface RiskMonitoringEventService {

    List<RiskMonitoringEvent> findAll();

    Optional<RiskMonitoringEvent> findById(String id);

    RiskMonitoringEvent create(RiskMonitoringEvent entity);

    RiskMonitoringEvent update(String id, RiskMonitoringEvent entity);

    void deleteById(String id);
}
