package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.Partner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerRepository extends JpaRepository<Partner, String> {
}
