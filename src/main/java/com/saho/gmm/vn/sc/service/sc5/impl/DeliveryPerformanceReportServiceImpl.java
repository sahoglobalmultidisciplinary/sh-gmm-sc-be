package com.saho.gmm.vn.sc.service.sc5.impl;

import com.saho.gmm.vn.sc.service.sc5.DeliveryPerformanceReportService;
import com.saho.gmm.vn.sc.repository.entity.sc5.DeliveryPerformanceReport;
import com.saho.gmm.vn.sc.repository.sc5.DeliveryPerformanceReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryPerformanceReportServiceImpl implements DeliveryPerformanceReportService {

    private final DeliveryPerformanceReportRepository deliveryPerformanceReportRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DeliveryPerformanceReport> findAll() {
        return deliveryPerformanceReportRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DeliveryPerformanceReport> findById(String id) {
        return deliveryPerformanceReportRepository.findById(id);
    }

    @Override
    public DeliveryPerformanceReport create(DeliveryPerformanceReport entity) {
        return deliveryPerformanceReportRepository.save(entity);
    }

    @Override
    public DeliveryPerformanceReport update(String id, DeliveryPerformanceReport entity) {
        return deliveryPerformanceReportRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        deliveryPerformanceReportRepository.deleteById(id);
    }
}
