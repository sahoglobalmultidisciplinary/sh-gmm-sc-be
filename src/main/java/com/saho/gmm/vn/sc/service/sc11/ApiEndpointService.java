package com.saho.gmm.vn.sc.service.sc11;

import com.saho.gmm.vn.sc.repository.entity.sc11.ApiEndpoint;

import java.util.List;
import java.util.Optional;

public interface ApiEndpointService {

    List<ApiEndpoint> findAll();

    Optional<ApiEndpoint> findById(String id);

    ApiEndpoint create(ApiEndpoint entity);

    ApiEndpoint update(String id, ApiEndpoint entity);

    void deleteById(String id);
}
