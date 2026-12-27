package com.saho.gmm.vn.sc.service.sc8;

import com.saho.gmm.vn.sc.repository.entity.sc8.SharedDocument;

import java.util.List;
import java.util.Optional;

public interface SharedDocumentService {

    List<SharedDocument> findAll();

    Optional<SharedDocument> findById(String id);

    SharedDocument create(SharedDocument entity);

    SharedDocument update(String id, SharedDocument entity);

    void deleteById(String id);
}
