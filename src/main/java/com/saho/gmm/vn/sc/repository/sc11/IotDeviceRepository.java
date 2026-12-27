package com.saho.gmm.vn.sc.repository.sc11;

import com.saho.gmm.vn.sc.repository.entity.sc11.IotDevice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IotDeviceRepository extends JpaRepository<IotDevice, String> {
}
