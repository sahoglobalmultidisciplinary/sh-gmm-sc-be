package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.PartnerDataSyncLog;

import java.util.List;
import java.util.Optional;

public interface PartnerDataSyncLogService {

    List<PartnerDataSyncLog> findAll();

    Optional<PartnerDataSyncLog> findById(String id);

    PartnerDataSyncLog create(PartnerDataSyncLog entity);

    PartnerDataSyncLog update(String id, PartnerDataSyncLog entity);

    void deleteById(String id);
}
