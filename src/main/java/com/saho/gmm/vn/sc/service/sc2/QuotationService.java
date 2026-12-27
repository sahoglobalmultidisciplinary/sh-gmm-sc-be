package com.saho.gmm.vn.sc.service.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.Quotation;

import java.util.List;
import java.util.Optional;

public interface QuotationService {

    List<Quotation> findAll();

    Optional<Quotation> findById(String id);

    Quotation create(Quotation entity);

    Quotation update(String id, Quotation entity);

    void deleteById(String id);
}
