package com.saho.gmm.vn.sc.repository.sc4;

import com.saho.gmm.vn.sc.repository.entity.sc4.LocationInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocationInventoryRepository extends JpaRepository<LocationInventory, String> {
}
