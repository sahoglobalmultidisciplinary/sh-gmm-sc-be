package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.DeliverySchedule;

import java.util.List;
import java.util.Optional;

public interface DeliveryScheduleService {

    List<DeliverySchedule> findAll();

    Optional<DeliverySchedule> findById(String id);

    DeliverySchedule create(DeliverySchedule entity);

    DeliverySchedule update(String id, DeliverySchedule entity);

    void deleteById(String id);
}
