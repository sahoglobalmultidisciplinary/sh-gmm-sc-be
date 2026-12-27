package com.saho.gmm.vn.sc.repository.sc7;

import com.saho.gmm.vn.sc.repository.entity.sc7.SalesChannelConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesChannelConfigRepository extends JpaRepository<SalesChannelConfig, String> {
}
