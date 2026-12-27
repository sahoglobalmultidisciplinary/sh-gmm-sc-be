package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PartnerCertification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerCertificationRepository extends JpaRepository<PartnerCertification, String> {
}
