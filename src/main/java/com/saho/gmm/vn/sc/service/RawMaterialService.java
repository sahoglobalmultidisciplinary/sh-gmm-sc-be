package com.saho.gmm.vn.sc.service;

import com.saho.gmm.vn.sc.repository.entity.RawMaterial;

import java.util.List;
import java.util.Optional;

public interface RawMaterialService {

    List<RawMaterial> findAll();

    Optional<RawMaterial> findById(String id);

    RawMaterial create(RawMaterial entity);

    RawMaterial update(String id, RawMaterial entity);

    void deleteById(String id);
}
