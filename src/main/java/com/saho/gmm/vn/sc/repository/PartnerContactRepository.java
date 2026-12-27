package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.PartnerContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerContactRepository extends JpaRepository<PartnerContact, String> {
}
