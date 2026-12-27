package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.SalesOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesOrderItemRepository extends JpaRepository<SalesOrderItem, String> {
}
