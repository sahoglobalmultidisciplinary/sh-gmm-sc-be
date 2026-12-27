package com.saho.gmm.vn.sc.service.sc7;

import com.saho.gmm.vn.sc.repository.entity.sc7.ReturnRequest;

import java.util.List;
import java.util.Optional;

public interface ReturnRequestService {

    List<ReturnRequest> findAll();

    Optional<ReturnRequest> findById(String id);

    ReturnRequest create(ReturnRequest entity);

    ReturnRequest update(String id, ReturnRequest entity);

    void deleteById(String id);
}
