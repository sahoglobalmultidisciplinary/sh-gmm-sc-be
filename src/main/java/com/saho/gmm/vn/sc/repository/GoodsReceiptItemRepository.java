package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.GoodsReceiptItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodsReceiptItemRepository extends JpaRepository<GoodsReceiptItem, String> {
}
