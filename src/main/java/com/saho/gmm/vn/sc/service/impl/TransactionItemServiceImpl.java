package com.saho.gmm.vn.sc.service.impl;

import com.saho.gmm.vn.sc.service.TransactionItemService;
import com.saho.gmm.vn.sc.repository.entity.TransactionItem;
import com.saho.gmm.vn.sc.repository.TransactionItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionItemServiceImpl implements TransactionItemService {

    private final TransactionItemRepository transactionItemRepository;

    @Override
    @Transactional(readOnly = true)
    public List<TransactionItem> findAll() {
        return transactionItemRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TransactionItem> findById(String id) {
        return transactionItemRepository.findById(id);
    }

    @Override
    public TransactionItem create(TransactionItem entity) {
        return transactionItemRepository.save(entity);
    }

    @Override
    public TransactionItem update(String id, TransactionItem entity) {
        return transactionItemRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        transactionItemRepository.deleteById(id);
    }
}
