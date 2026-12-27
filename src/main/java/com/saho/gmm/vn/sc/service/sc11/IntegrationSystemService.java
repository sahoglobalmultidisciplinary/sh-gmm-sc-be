package com.saho.gmm.vn.sc.service.sc11;

import com.saho.gmm.vn.sc.repository.entity.sc11.IntegrationSystem;

import java.util.List;
import java.util.Optional;

public interface IntegrationSystemService {

    List<IntegrationSystem> findAll();

    Optional<IntegrationSystem> findById(String id);

    IntegrationSystem create(IntegrationSystem entity);

    IntegrationSystem update(String id, IntegrationSystem entity);

    void deleteById(String id);
}
