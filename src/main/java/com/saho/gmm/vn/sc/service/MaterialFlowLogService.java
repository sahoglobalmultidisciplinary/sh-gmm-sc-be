package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.MaterialFlowLog;

import java.util.List;
import java.util.Optional;

public interface MaterialFlowLogService {

    List<MaterialFlowLog> findAll();

    Optional<MaterialFlowLog> findById(String id);

    MaterialFlowLog create(MaterialFlowLog entity);

    MaterialFlowLog update(String id, MaterialFlowLog entity);

    void deleteById(String id);
}
