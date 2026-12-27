package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.GoodsIssueItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodsIssueItemRepository extends JpaRepository<GoodsIssueItem, String> {
}
