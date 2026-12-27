package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PriceNegotiation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PriceNegotiationRepository extends JpaRepository<PriceNegotiation, String> {
}
