package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.ApiCredential;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApiCredentialRepository extends JpaRepository<ApiCredential, String> {
}
