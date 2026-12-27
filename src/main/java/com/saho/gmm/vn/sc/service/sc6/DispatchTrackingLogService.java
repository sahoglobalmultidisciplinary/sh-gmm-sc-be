package com.saho.gmm.vn.sc.service.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.DispatchTrackingLog;

import java.util.List;
import java.util.Optional;

public interface DispatchTrackingLogService {

    List<DispatchTrackingLog> findAll();

    Optional<DispatchTrackingLog> findById(String id);

    DispatchTrackingLog create(DispatchTrackingLog entity);

    DispatchTrackingLog update(String id, DispatchTrackingLog entity);

    void deleteById(String id);
}
