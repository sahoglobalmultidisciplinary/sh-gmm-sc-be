package com.saho.gmm.vn.sc.service.sc3;

import com.saho.gmm.vn.sc.repository.entity.sc3.MachineMaintenanceSchedule;

import java.util.List;
import java.util.Optional;

public interface MachineMaintenanceScheduleService {

    List<MachineMaintenanceSchedule> findAll();

    Optional<MachineMaintenanceSchedule> findById(String id);

    MachineMaintenanceSchedule create(MachineMaintenanceSchedule entity);

    MachineMaintenanceSchedule update(String id, MachineMaintenanceSchedule entity);

    void deleteById(String id);
}
