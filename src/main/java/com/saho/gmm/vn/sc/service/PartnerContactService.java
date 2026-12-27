package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.PartnerContact;

import java.util.List;
import java.util.Optional;

public interface PartnerContactService {

    List<PartnerContact> findAll();

    Optional<PartnerContact> findById(String id);

    PartnerContact create(PartnerContact entity);

    PartnerContact update(String id, PartnerContact entity);

    void deleteById(String id);
}
