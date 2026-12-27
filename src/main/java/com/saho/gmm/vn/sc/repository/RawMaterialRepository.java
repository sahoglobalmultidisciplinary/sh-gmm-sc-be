package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.RawMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RawMaterialRepository extends JpaRepository<RawMaterial, String> {
}
