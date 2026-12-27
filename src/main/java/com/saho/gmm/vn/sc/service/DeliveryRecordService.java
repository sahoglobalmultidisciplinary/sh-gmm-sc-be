package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.DeliveryRecord;

import java.util.List;
import java.util.Optional;

public interface DeliveryRecordService {

    List<DeliveryRecord> findAll();

    Optional<DeliveryRecord> findById(String id);

    DeliveryRecord create(DeliveryRecord entity);

    DeliveryRecord update(String id, DeliveryRecord entity);

    void deleteById(String id);
}
