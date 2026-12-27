package com.saho.gmm.vn.sc.repository.sc5;

import com.saho.gmm.vn.sc.repository.entity.sc5.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, String> {
}
