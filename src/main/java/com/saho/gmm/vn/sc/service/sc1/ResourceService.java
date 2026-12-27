package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.Resource;

import java.util.List;
import java.util.Optional;

public interface ResourceService {

    List<Resource> findAll();

    Optional<Resource> findById(String id);

    Resource create(Resource entity);

    Resource update(String id, Resource entity);

    void deleteById(String id);
}
