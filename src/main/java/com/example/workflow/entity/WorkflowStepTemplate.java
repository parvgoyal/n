package com.example.workflow.entity;

import com.example.workflow.enums.ApprovalRule;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "workflow_step_template")
@Data
public class WorkflowStepTemplate {

    @Id
    @GeneratedValue
    private UUID id;

    // FIX: only ONE mapping, and must be @JsonIgnore to avoid recursion
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workflow_template_id")
    private WorkflowTemplate workflowTemplate;

    @Column(name = "step_order")
    private int stepOrder;

    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    private ApprovalRule approvalRule;

    private Integer requiredCount;
    private Integer slaHours;

    @Column(name = "is_optional")
    private boolean optional;

    // One-to-many approvers
    @OneToMany(mappedBy = "stepTemplate", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkflowStepApproverTemplate> approvers = new ArrayList<>();

    private Timestamp createdAt;
    private Timestamp updatedAt;

    @PrePersist
    public void onCreate() {
        Timestamp now = new Timestamp(System.currentTimeMillis());
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = new Timestamp(System.currentTimeMillis());
    }
}
