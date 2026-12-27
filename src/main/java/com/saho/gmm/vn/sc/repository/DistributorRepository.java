package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.Distributor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistributorRepository extends JpaRepository<Distributor, String> {
}
