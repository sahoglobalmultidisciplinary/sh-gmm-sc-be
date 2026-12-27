package com.saho.gmm.vn.sc.repository.entity.sc2;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "supplier_feedback")
@Getter
@Setter
public class SupplierFeedback extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "supplier_id", length = 36)
    private String supplierId;

    @Column(name = "evaluation_id", length = 36)
    private String evaluationId;

    @Column(name = "feedback_type", length = 50)
    private String feedbackType;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @Column(name = "sent_at")
    private OffsetDateTime sentAt;

    @Column(name = "response", columnDefinition = "TEXT")
    private String response;

    @Column(name = "status", length = 50)
    private String status;
}
