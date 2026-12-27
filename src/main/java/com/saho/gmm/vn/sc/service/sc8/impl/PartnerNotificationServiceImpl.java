package com.saho.gmm.vn.sc.service.sc8.impl;

import com.saho.gmm.vn.sc.service.sc8.PartnerNotificationService;
import com.saho.gmm.vn.sc.repository.entity.sc8.PartnerNotification;
import com.saho.gmm.vn.sc.repository.sc8.PartnerNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PartnerNotificationServiceImpl implements PartnerNotificationService {

    private final PartnerNotificationRepository partnerNotificationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PartnerNotification> findAll() {
        return partnerNotificationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PartnerNotification> findById(String id) {
        return partnerNotificationRepository.findById(id);
    }

    @Override
    public PartnerNotification create(PartnerNotification entity) {
        return partnerNotificationRepository.save(entity);
    }

    @Override
    public PartnerNotification update(String id, PartnerNotification entity) {
        return partnerNotificationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        partnerNotificationRepository.deleteById(id);
    }
}
