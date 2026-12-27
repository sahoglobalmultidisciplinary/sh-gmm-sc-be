package com.saho.gmm.vn.sc.service.sc7;

import com.saho.gmm.vn.sc.repository.entity.sc7.ReturnRequestItem;

import java.util.List;
import java.util.Optional;

public interface ReturnRequestItemService {

    List<ReturnRequestItem> findAll();

    Optional<ReturnRequestItem> findById(String id);

    ReturnRequestItem create(ReturnRequestItem entity);

    ReturnRequestItem update(String id, ReturnRequestItem entity);

    void deleteById(String id);
}
