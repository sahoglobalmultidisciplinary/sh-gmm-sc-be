package com.saho.gmm.vn.sc.service.sc4;

import com.saho.gmm.vn.sc.repository.entity.sc4.GoodsIssue;

import java.util.List;
import java.util.Optional;

public interface GoodsIssueService {

    List<GoodsIssue> findAll();

    Optional<GoodsIssue> findById(String id);

    GoodsIssue create(GoodsIssue entity);

    GoodsIssue update(String id, GoodsIssue entity);

    void deleteById(String id);
}
