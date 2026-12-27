package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.PartnerCertification;

import java.util.List;
import java.util.Optional;

public interface PartnerCertificationService {

    List<PartnerCertification> findAll();

    Optional<PartnerCertification> findById(String id);

    PartnerCertification create(PartnerCertification entity);

    PartnerCertification update(String id, PartnerCertification entity);

    void deleteById(String id);
}
