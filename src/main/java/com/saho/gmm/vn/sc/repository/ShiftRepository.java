package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.Shift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShiftRepository extends JpaRepository<Shift, String> {
}
