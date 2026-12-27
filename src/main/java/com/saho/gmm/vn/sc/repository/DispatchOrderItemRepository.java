package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DispatchOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DispatchOrderItemRepository extends JpaRepository<DispatchOrderItem, String> {
}
