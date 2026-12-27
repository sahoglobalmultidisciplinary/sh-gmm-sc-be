package com.saho.gmm.vn.sc.service.sc10;

import com.saho.gmm.vn.sc.repository.entity.sc10.IncidentActionsTaken;

import java.util.List;
import java.util.Optional;

public interface IncidentActionsTakenService {

    List<IncidentActionsTaken> findAll();

    Optional<IncidentActionsTaken> findById(String id);

    IncidentActionsTaken create(IncidentActionsTaken entity);

    IncidentActionsTaken update(String id, IncidentActionsTaken entity);

    void deleteById(String id);
}
