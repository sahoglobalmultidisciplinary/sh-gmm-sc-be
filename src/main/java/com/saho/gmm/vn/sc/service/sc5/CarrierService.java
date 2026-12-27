package com.saho.gmm.vn.sc.service.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.Carrier;

import java.util.List;
import java.util.Optional;

public interface CarrierService {

    List<Carrier> findAll();

    Optional<Carrier> findById(String id);

    Carrier create(Carrier entity);

    Carrier update(String id, Carrier entity);

    void deleteById(String id);
}
