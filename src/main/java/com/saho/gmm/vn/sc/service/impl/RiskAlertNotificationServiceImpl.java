package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.RiskAlertNotificationService;
import com.saho.gmm.vn.sc.repository.entity.RiskAlertNotification;
import com.saho.gmm.vn.sc.repository.RiskAlertNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RiskAlertNotificationServiceImpl implements RiskAlertNotificationService {

    private final RiskAlertNotificationRepository riskAlertNotificationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RiskAlertNotification> findAll() {
        return riskAlertNotificationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RiskAlertNotification> findById(String id) {
        return riskAlertNotificationRepository.findById(id);
    }

    @Override
    public RiskAlertNotification create(RiskAlertNotification entity) {
        return riskAlertNotificationRepository.save(entity);
    }

    @Override
    public RiskAlertNotification update(String id, RiskAlertNotification entity) {
        return riskAlertNotificationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        riskAlertNotificationRepository.deleteById(id);
    }
}
