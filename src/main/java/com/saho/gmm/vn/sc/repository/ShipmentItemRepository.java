package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ShipmentItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipmentItemRepository extends JpaRepository<ShipmentItem, String> {
}
