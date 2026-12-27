package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.DeliveryPerformanceReport;

import java.util.List;
import java.util.Optional;

public interface DeliveryPerformanceReportService {

    List<DeliveryPerformanceReport> findAll();

    Optional<DeliveryPerformanceReport> findById(String id);

    DeliveryPerformanceReport create(DeliveryPerformanceReport entity);

    DeliveryPerformanceReport update(String id, DeliveryPerformanceReport entity);

    void deleteById(String id);
}
