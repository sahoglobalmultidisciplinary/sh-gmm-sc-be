package com.saho.gmm.vn.sc.repository.entity.sc8;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.saho.gmm.vn.sc.repository.entity.BaseEntity;

@Entity
@Table(name = "collaboration_workspace_members")
@Getter
@Setter
public class CollaborationWorkspaceMember extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "workspace_id", length = 36)
    private String workspaceId;

    @Column(name = "partner_id", length = 36)
    private String partnerId;

    @Column(name = "member_name", length = 255)
    private String memberName;

    @Column(name = "role", length = 100)
    private String role;
}
