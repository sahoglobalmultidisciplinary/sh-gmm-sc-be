package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.InventoryAuditSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryAuditSessionRepository extends JpaRepository<InventoryAuditSession, String> {
}
