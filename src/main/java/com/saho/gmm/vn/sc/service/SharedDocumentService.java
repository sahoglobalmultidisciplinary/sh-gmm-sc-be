package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.SharedDocument;

import java.util.List;
import java.util.Optional;

public interface SharedDocumentService {

    List<SharedDocument> findAll();

    Optional<SharedDocument> findById(String id);

    SharedDocument create(SharedDocument entity);

    SharedDocument update(String id, SharedDocument entity);

    void deleteById(String id);
}
