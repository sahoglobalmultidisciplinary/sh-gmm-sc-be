package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.QuotationItem;

import java.util.List;
import java.util.Optional;

public interface QuotationItemService {

    List<QuotationItem> findAll();

    Optional<QuotationItem> findById(String id);

    QuotationItem create(QuotationItem entity);

    QuotationItem update(String id, QuotationItem entity);

    void deleteById(String id);
}
