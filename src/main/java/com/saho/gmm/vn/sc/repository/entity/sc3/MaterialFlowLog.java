package com.saho.gmm.vn.sc.repository.entity.sc3;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "material_flow_logs")
@Getter
@Setter
public class MaterialFlowLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "work_order_id", length = 36)
    private String workOrderId;

    @Column(name = "raw_material_id", length = 36)
    private String rawMaterialId;

    @Column(name = "from_stage_id", length = 36)
    private String fromStageId;

    @Column(name = "to_stage_id", length = 36)
    private String toStageId;

    @Column(name = "quantity", precision = 18, scale = 3)
    private BigDecimal quantity;

    @Column(name = "transferred_at")
    private OffsetDateTime transferredAt;

    @Column(name = "waste_quantity", precision = 18, scale = 3)
    private BigDecimal wasteQuantity;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
