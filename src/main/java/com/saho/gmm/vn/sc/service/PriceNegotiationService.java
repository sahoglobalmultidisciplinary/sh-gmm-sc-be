package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.PriceNegotiation;

import java.util.List;
import java.util.Optional;

public interface PriceNegotiationService {

    List<PriceNegotiation> findAll();

    Optional<PriceNegotiation> findById(String id);

    PriceNegotiation create(PriceNegotiation entity);

    PriceNegotiation update(String id, PriceNegotiation entity);

    void deleteById(String id);
}
