package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.QuotationItemService;
import com.saho.gmm.vn.sc.repository.entity.QuotationItem;
import com.saho.gmm.vn.sc.repository.QuotationItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class QuotationItemServiceImpl implements QuotationItemService {

    private final QuotationItemRepository quotationItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<QuotationItem> findAll() {
        return quotationItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<QuotationItem> findById(String id) {
        return quotationItemRepository.findById(id);
    }

    @Override
    public QuotationItem create(QuotationItem entity) {
        return quotationItemRepository.save(entity);
    }

    @Override
    public QuotationItem update(String id, QuotationItem entity) {
        return quotationItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        quotationItemRepository.deleteById(id);
    }
}
