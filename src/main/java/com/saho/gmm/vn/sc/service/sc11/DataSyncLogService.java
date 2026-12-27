package com.saho.gmm.vn.sc.service.sc11;

import com.saho.gmm.vn.sc.repository.entity.sc11.DataSyncLog;

import java.util.List;
import java.util.Optional;

public interface DataSyncLogService {

    List<DataSyncLog> findAll();

    Optional<DataSyncLog> findById(String id);

    DataSyncLog create(DataSyncLog entity);

    DataSyncLog update(String id, DataSyncLog entity);

    void deleteById(String id);
}
