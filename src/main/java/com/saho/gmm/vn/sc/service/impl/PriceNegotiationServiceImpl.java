package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.PriceNegotiationService;
import com.saho.gmm.vn.sc.repository.entity.PriceNegotiation;
import com.saho.gmm.vn.sc.repository.PriceNegotiationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PriceNegotiationServiceImpl implements PriceNegotiationService {

    private final PriceNegotiationRepository priceNegotiationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PriceNegotiation> findAll() {
        return priceNegotiationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PriceNegotiation> findById(String id) {
        return priceNegotiationRepository.findById(id);
    }

    @Override
    public PriceNegotiation create(PriceNegotiation entity) {
        return priceNegotiationRepository.save(entity);
    }

    @Override
    public PriceNegotiation update(String id, PriceNegotiation entity) {
        return priceNegotiationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        priceNegotiationRepository.deleteById(id);
    }
}
