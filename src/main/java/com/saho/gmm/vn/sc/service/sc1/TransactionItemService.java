package com.saho.gmm.vn.sc.service.sc1;

import com.saho.gmm.vn.sc.repository.entity.sc1.TransactionItem;

import java.util.List;
import java.util.Optional;

public interface TransactionItemService {

    List<TransactionItem> findAll();

    Optional<TransactionItem> findById(String id);

    TransactionItem create(TransactionItem entity);

    TransactionItem update(String id, TransactionItem entity);

    void deleteById(String id);
}
