package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Quotation;

import java.util.List;
import java.util.Optional;

public interface QuotationService {

    List<Quotation> findAll();

    Optional<Quotation> findById(String id);

    Quotation create(Quotation entity);

    Quotation update(String id, Quotation entity);

    void deleteById(String id);
}
