package com.saho.gmm.vn.sc.service.sc11;

import com.saho.gmm.vn.sc.repository.entity.sc11.ApiRequestLog;

import java.util.List;
import java.util.Optional;

public interface ApiRequestLogService {

    List<ApiRequestLog> findAll();

    Optional<ApiRequestLog> findById(String id);

    ApiRequestLog create(ApiRequestLog entity);

    ApiRequestLog update(String id, ApiRequestLog entity);

    void deleteById(String id);
}
