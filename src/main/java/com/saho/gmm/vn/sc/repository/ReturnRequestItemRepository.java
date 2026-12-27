package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ReturnRequestItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReturnRequestItemRepository extends JpaRepository<ReturnRequestItem, String> {
}
