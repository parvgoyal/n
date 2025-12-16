package com.example.workflow.entity;

import com.example.workflow.enums.ApproverType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "workflow_step_approver_template")
@Data
public class WorkflowStepApproverTemplate {

    @Id
    @GeneratedValue
    private UUID id;

    // FIX: only ONE mapping — with @JsonIgnore to break recursion
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_template_id")
    private WorkflowStepTemplate stepTemplate;

    @Enumerated(EnumType.STRING)
    private ApproverType approverType;

    private UUID approverRefId;
    private String dynamicKey;

    @Column(name = "is_mandatory")
    private boolean mandatory = true;

    private Timestamp createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = new Timestamp(System.currentTimeMillis());
    }
}
