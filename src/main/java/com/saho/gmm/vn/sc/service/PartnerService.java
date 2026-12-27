package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Partner;

import java.util.List;
import java.util.Optional;

public interface PartnerService {

    List<Partner> findAll();

    Optional<Partner> findById(String id);

    Partner create(Partner entity);

    Partner update(String id, Partner entity);

    void deleteById(String id);
}
