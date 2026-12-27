package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ContractDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractDocumentRepository extends JpaRepository<ContractDocument, String> {
}
