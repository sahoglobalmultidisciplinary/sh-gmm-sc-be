package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.IotDevice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IotDeviceRepository extends JpaRepository<IotDevice, String> {
}
