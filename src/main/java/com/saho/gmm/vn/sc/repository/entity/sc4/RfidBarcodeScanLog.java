package com.saho.gmm.vn.sc.repository.entity.sc4;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;
import java.time.OffsetDateTime;

@Entity
@Table(name = "rfid_barcode_scan_logs")
@Getter
@Setter
public class RfidBarcodeScanLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "location_id", length = 36)
    private String locationId;

    @Column(name = "scan_type", length = 50)
    private String scanType;

    @Column(name = "scan_event", length = 100)
    private String scanEvent;

    @Column(name = "barcode_value", length = 500)
    private String barcodeValue;

    @Column(name = "rfid_tag", length = 500)
    private String rfidTag;

    @Column(name = "device_id", length = 255)
    private String deviceId;

    @Column(name = "operator", length = 255)
    private String operator;

    @Column(name = "scanned_at")
    private OffsetDateTime scannedAt;

    @Column(name = "ref_doc_id", length = 36)
    private String refDocId;

    @Column(name = "ref_doc_type", length = 100)
    private String refDocType;

    @Column(name = "metadata", columnDefinition = "jsonb")
    private String metadata;
}
