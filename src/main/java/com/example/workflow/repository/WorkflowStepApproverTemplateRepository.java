package com.example.workflow.repository;

import com.example.workflow.entity.WorkflowStepApproverTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WorkflowStepApproverTemplateRepository extends JpaRepository<WorkflowStepApproverTemplate, UUID> {}
