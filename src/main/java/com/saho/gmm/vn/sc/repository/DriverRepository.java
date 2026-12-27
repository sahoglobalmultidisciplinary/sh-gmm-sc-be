package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRepository extends JpaRepository<Driver, String> {
}
