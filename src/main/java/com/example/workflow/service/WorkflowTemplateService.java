package com.example.workflow.service;

import com.example.workflow.entity.WorkflowStepApproverTemplate;
import com.example.workflow.entity.WorkflowStepTemplate;
import com.example.workflow.entity.WorkflowTemplate;
import com.example.workflow.repository.WorkflowTemplateRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class WorkflowTemplateService {

    private final WorkflowTemplateRepository repository;

    public WorkflowTemplateService(WorkflowTemplateRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public WorkflowTemplate create(WorkflowTemplate template) {
        Timestamp now = new Timestamp(System.currentTimeMillis());
        template.setCreatedAt(now);
        template.setUpdatedAt(now);

        for (WorkflowStepTemplate step : template.getSteps()) {
            step.setWorkflowTemplate(template);
            step.setCreatedAt(now);
            step.setUpdatedAt(now);

            for (WorkflowStepApproverTemplate approver : step.getApprovers()) {
                approver.setStepTemplate(step);
                approver.setCreatedAt(now);
            }
        }

        return repository.save(template);
    }

    // GET BY ID
    public WorkflowTemplate getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workflow not found"));
    }

    // GET ALL  ← THIS IS WHAT YOU ASKED FOR
    public List<WorkflowTemplate> getAll() {
        return repository.findAll();
    }

    // UPDATE
    public WorkflowTemplate update(UUID id, WorkflowTemplate updated) {
        WorkflowTemplate existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workflow not found"));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setModuleKey(updated.getModuleKey());
        existing.setDepartmentId(updated.getDepartmentId());
        existing.setCreatedBy(updated.getCreatedBy());
        existing.setApprovalMode(updated.getApprovalMode());
        existing.setActive(updated.isActive());
        existing.setDefault(updated.isDefault());
        existing.setVersion(updated.getVersion());
        existing.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

        existing.getSteps().clear();

        for (WorkflowStepTemplate step : updated.getSteps()) {
            step.setWorkflowTemplate(existing);
            step.setCreatedAt(new Timestamp(System.currentTimeMillis()));
            step.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

            for (WorkflowStepApproverTemplate approver : step.getApprovers()) {
                approver.setStepTemplate(step);
                approver.setCreatedAt(new Timestamp(System.currentTimeMillis()));
            }

            existing.getSteps().add(step);
        }

        return repository.save(existing);
    }

    // DELETE
    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Workflow not found");
        }
        repository.deleteById(id);
    }
}
