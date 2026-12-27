package com.saho.gmm.vn.sc.service.sc4;

import com.saho.gmm.vn.sc.repository.entity.sc4.GoodsIssueItem;

import java.util.List;
import java.util.Optional;

public interface GoodsIssueItemService {

    List<GoodsIssueItem> findAll();

    Optional<GoodsIssueItem> findById(String id);

    GoodsIssueItem create(GoodsIssueItem entity);

    GoodsIssueItem update(String id, GoodsIssueItem entity);

    void deleteById(String id);
}
