package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.Quotation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuotationRepository extends JpaRepository<Quotation, String> {
}
