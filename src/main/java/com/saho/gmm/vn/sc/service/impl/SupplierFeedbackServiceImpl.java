package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.SupplierFeedbackService;
import com.saho.gmm.vn.sc.repository.entity.SupplierFeedback;
import com.saho.gmm.vn.sc.repository.SupplierFeedbackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SupplierFeedbackServiceImpl implements SupplierFeedbackService {

    private final SupplierFeedbackRepository supplierFeedbackRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SupplierFeedback> findAll() {
        return supplierFeedbackRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplierFeedback> findById(String id) {
        return supplierFeedbackRepository.findById(id);
    }

    @Override
    public SupplierFeedback create(SupplierFeedback entity) {
        return supplierFeedbackRepository.save(entity);
    }

    @Override
    public SupplierFeedback update(String id, SupplierFeedback entity) {
        return supplierFeedbackRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        supplierFeedbackRepository.deleteById(id);
    }
}
