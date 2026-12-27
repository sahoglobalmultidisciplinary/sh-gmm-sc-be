package com.saho.gmm.vn.sc.service.sc1.impl;

import com.saho.gmm.vn.sc.service.sc1.TransactionService;
import com.saho.gmm.vn.sc.repository.entity.sc1.Transaction;
import com.saho.gmm.vn.sc.repository.sc1.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Transaction> findAll() {
        return transactionRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Transaction> findById(String id) {
        return transactionRepository.findById(id);
    }

    @Override
    public Transaction create(Transaction entity) {
        return transactionRepository.save(entity);
    }

    @Override
    public Transaction update(String id, Transaction entity) {
        return transactionRepository.save(entity);
    }

    @Override
    public void deleteById(String id) {
        transactionRepository.deleteById(id);
    }
}
