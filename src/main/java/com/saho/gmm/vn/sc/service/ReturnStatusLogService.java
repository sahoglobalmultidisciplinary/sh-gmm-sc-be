package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ReturnStatusLog;

import java.util.List;
import java.util.Optional;

public interface ReturnStatusLogService {

    List<ReturnStatusLog> findAll();

    Optional<ReturnStatusLog> findById(String id);

    ReturnStatusLog create(ReturnStatusLog entity);

    ReturnStatusLog update(String id, ReturnStatusLog entity);

    void deleteById(String id);
}
