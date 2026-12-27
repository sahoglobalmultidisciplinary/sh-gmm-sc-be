package com.saho.gmm.vn.sc.service.sc6;

import com.saho.gmm.vn.sc.repository.entity.sc6.Distributor;

import java.util.List;
import java.util.Optional;

public interface DistributorService {

    List<Distributor> findAll();

    Optional<Distributor> findById(String id);

    Distributor create(Distributor entity);

    Distributor update(String id, Distributor entity);

    void deleteById(String id);
}
