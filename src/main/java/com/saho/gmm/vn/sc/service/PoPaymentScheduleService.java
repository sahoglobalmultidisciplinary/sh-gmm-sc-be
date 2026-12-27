package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.PoPaymentSchedule;

import java.util.List;
import java.util.Optional;

public interface PoPaymentScheduleService {

    List<PoPaymentSchedule> findAll();

    Optional<PoPaymentSchedule> findById(String id);

    PoPaymentSchedule create(PoPaymentSchedule entity);

    PoPaymentSchedule update(String id, PoPaymentSchedule entity);

    void deleteById(String id);
}
