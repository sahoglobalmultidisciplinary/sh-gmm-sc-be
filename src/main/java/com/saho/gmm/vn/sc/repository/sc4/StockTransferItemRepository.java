package com.saho.gmm.vn.sc.repository.sc4;

import com.saho.gmm.vn.sc.repository.entity.sc4.StockTransferItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockTransferItemRepository extends JpaRepository<StockTransferItem, String> {
}
