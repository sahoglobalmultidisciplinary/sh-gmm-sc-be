package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, String> {
}
