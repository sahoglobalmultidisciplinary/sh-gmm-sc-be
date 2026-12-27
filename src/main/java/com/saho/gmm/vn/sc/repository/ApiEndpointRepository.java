package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ApiEndpoint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApiEndpointRepository extends JpaRepository<ApiEndpoint, String> {
}
