package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DispatchOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DispatchOrderRepository extends JpaRepository<DispatchOrder, String> {
}
