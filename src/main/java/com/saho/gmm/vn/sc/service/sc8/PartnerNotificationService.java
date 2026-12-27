package com.saho.gmm.vn.sc.service.sc8;

import com.saho.gmm.vn.sc.repository.entity.sc8.PartnerNotification;

import java.util.List;
import java.util.Optional;

public interface PartnerNotificationService {

    List<PartnerNotification> findAll();

    Optional<PartnerNotification> findById(String id);

    PartnerNotification create(PartnerNotification entity);

    PartnerNotification update(String id, PartnerNotification entity);

    void deleteById(String id);
}
