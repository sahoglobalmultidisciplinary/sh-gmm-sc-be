package com.saho.gmm.vn.sc.repository;

import com.saho.gmm.vn.sc.repository.entity.MachineMaintenanceSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MachineMaintenanceScheduleRepository extends JpaRepository<MachineMaintenanceSchedule, String> {
}
