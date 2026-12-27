package com.saho.gmm.vn.sc.service.sc8;

import com.saho.gmm.vn.sc.repository.entity.sc8.PartnerInteractionLog;

import java.util.List;
import java.util.Optional;

public interface PartnerInteractionLogService {

    List<PartnerInteractionLog> findAll();

    Optional<PartnerInteractionLog> findById(String id);

    PartnerInteractionLog create(PartnerInteractionLog entity);

    PartnerInteractionLog update(String id, PartnerInteractionLog entity);

    void deleteById(String id);
}
