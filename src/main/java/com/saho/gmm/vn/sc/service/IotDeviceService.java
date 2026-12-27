package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.IotDevice;

import java.util.List;
import java.util.Optional;

public interface IotDeviceService {

    List<IotDevice> findAll();

    Optional<IotDevice> findById(String id);

    IotDevice create(IotDevice entity);

    IotDevice update(String id, IotDevice entity);

    void deleteById(String id);
}
