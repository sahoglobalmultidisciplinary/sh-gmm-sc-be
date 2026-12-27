package com.saho.gmm.vn.sc.repository.sc2;

import com.saho.gmm.vn.sc.repository.entity.sc2.PriceNegotiation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PriceNegotiationRepository extends JpaRepository<PriceNegotiation, String> {
}
