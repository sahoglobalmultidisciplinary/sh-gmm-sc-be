package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.Carrier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarrierRepository extends JpaRepository<Carrier, String> {
}
