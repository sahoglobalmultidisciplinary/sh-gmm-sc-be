package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Resource;

import java.util.List;
import java.util.Optional;

public interface ResourceService {

    List<Resource> findAll();

    Optional<Resource> findById(String id);

    Resource create(Resource entity);

    Resource update(String id, Resource entity);

    void deleteById(String id);
}
