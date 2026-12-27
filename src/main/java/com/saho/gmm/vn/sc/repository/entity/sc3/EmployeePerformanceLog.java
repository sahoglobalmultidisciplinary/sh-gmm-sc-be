package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employee_performance_logs")
@Getter
@Setter
public class EmployeePerformanceLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "employee_id", length = 36)
    private String employeeId;

    @Column(name = "work_date")
    private LocalDate workDate;

    @Column(name = "shift_id", length = 36)
    private String shiftId;

    @Column(name = "hours_worked", precision = 5, scale = 2)
    private BigDecimal hoursWorked;

    @Column(name = "tasks_completed")
    private Integer tasksCompleted;

    @Column(name = "productivity_score", precision = 5, scale = 2)
    private BigDecimal productivityScore;

    @Column(name = "quality_score", precision = 5, scale = 2)
    private BigDecimal qualityScore;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
