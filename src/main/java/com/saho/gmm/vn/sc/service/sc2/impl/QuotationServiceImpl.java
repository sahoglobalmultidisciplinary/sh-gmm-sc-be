package com.saho.gmm.vn.sc.service.sc2.impl;

import com.saho.gmm.vn.sc.service.sc2.QuotationService;
import com.saho.gmm.vn.sc.repository.entity.sc2.Quotation;
import com.saho.gmm.vn.sc.repository.sc2.QuotationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class QuotationServiceImpl implements QuotationService {

    private final QuotationRepository quotationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Quotation> findAll() {
        return quotationRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Quotation> findById(String id) {
        return quotationRepository.findById(id);
    }

    @Override
    public Quotation create(Quotation entity) {
        return quotationRepository.save(entity);
    }

    @Override
    public Quotation update(String id, Quotation entity) {
        return quotationRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        quotationRepository.deleteById(id);
    }
}
