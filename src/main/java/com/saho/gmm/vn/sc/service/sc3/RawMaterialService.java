package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.RawMaterial;

import java.util.List;
import java.util.Optional;

public interface RawMaterialService {

    List<RawMaterial> findAll();

    Optional<RawMaterial> findById(String id);

    RawMaterial create(RawMaterial entity);

    RawMaterial update(String id, RawMaterial entity);

    void deleteById(String id);
}
