package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.PartnerNotificationService;
import com.saho.gmm.vn.sc.repository.entity.PartnerNotification;
import com.saho.gmm.vn.sc.repository.PartnerNotificationRepository;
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
