package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.MaterialFlowLog;

import java.util.List;
import java.util.Optional;

public interface MaterialFlowLogService {

    List<MaterialFlowLog> findAll();

    Optional<MaterialFlowLog> findById(String id);

    MaterialFlowLog create(MaterialFlowLog entity);

    MaterialFlowLog update(String id, MaterialFlowLog entity);

    void deleteById(String id);
}
