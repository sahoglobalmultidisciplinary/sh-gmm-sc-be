package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionService {

    List<Transaction> findAll();

    Optional<Transaction> findById(String id);

    Transaction create(Transaction entity);

    Transaction update(String id, Transaction entity);

    void deleteById(String id);
}
