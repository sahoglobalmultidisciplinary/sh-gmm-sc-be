package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.IncidentRecord;

import java.util.List;
import java.util.Optional;

public interface IncidentRecordService {

    List<IncidentRecord> findAll();

    Optional<IncidentRecord> findById(String id);

    IncidentRecord create(IncidentRecord entity);

    IncidentRecord update(String id, IncidentRecord entity);

    void deleteById(String id);
}
