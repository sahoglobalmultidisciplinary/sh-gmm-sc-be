package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.ApiCredential;

import java.util.List;
import java.util.Optional;

public interface ApiCredentialService {

    List<ApiCredential> findAll();

    Optional<ApiCredential> findById(String id);

    ApiCredential create(ApiCredential entity);

    ApiCredential update(String id, ApiCredential entity);

    void deleteById(String id);
}
