package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, String> {
}
