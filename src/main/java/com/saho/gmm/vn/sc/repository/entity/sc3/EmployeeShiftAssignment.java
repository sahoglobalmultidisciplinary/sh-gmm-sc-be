package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "employee_shift_assignments")
@Getter
@Setter
public class EmployeeShiftAssignment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "employee_id", length = 36)
    private String employeeId;

    @Column(name = "shift_id", length = 36)
    private String shiftId;

    @Column(name = "work_date")
    private LocalDate workDate;

    @Column(name = "actual_start")
    private OffsetDateTime actualStart;

    @Column(name = "actual_end")
    private OffsetDateTime actualEnd;

    @Column(name = "work_order_id", length = 36)
    private String workOrderId;

    @Column(name = "status", length = 50)
    private String status;
}
