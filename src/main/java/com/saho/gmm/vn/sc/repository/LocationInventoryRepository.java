package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.LocationInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocationInventoryRepository extends JpaRepository<LocationInventory, String> {
}
