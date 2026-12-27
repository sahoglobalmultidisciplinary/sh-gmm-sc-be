package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.DistributionChannel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistributionChannelRepository extends JpaRepository<DistributionChannel, String> {
}
