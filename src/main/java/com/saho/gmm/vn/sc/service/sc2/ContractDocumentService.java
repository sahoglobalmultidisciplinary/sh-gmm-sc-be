package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.ContractDocument;

import java.util.List;
import java.util.Optional;

public interface ContractDocumentService {

    List<ContractDocument> findAll();

    Optional<ContractDocument> findById(String id);

    ContractDocument create(ContractDocument entity);

    ContractDocument update(String id, ContractDocument entity);

    void deleteById(String id);
}
