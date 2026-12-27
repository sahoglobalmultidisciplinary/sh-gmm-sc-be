package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.RfidBarcodeScanLog;

import java.util.List;
import java.util.Optional;

public interface RfidBarcodeScanLogService {

    List<RfidBarcodeScanLog> findAll();

    Optional<RfidBarcodeScanLog> findById(String id);

    RfidBarcodeScanLog create(RfidBarcodeScanLog entity);

    RfidBarcodeScanLog update(String id, RfidBarcodeScanLog entity);

    void deleteById(String id);
}
