package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionService {

    List<Transaction> findAll();

    Optional<Transaction> findById(String id);

    Transaction create(Transaction entity);

    Transaction update(String id, Transaction entity);

    void deleteById(String id);
}
