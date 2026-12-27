package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.IotAlert;

import java.util.List;
import java.util.Optional;

public interface IotAlertService {

    List<IotAlert> findAll();

    Optional<IotAlert> findById(String id);

    IotAlert create(IotAlert entity);

    IotAlert update(String id, IotAlert entity);

    void deleteById(String id);
}
