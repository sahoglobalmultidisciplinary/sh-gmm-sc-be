package com.saho.gmm.vn.sc.repository.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.RawMaterialStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RawMaterialStockRepository extends JpaRepository<RawMaterialStock, String> {
}
