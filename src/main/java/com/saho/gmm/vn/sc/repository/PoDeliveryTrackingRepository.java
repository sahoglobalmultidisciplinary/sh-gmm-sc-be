package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PoDeliveryTracking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PoDeliveryTrackingRepository extends JpaRepository<PoDeliveryTracking, String> {
}
