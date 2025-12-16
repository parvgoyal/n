CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE TABLE workflow_template (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(200) NOT NULL,
    description TEXT,
    department_id UUID,
    module_key VARCHAR(100),
    approval_mode VARCHAR(20) NOT NULL,
    is_default BOOLEAN NOT NULL DEFAULT FALSE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    version INT NOT NULL DEFAULT 1,
    created_by UUID NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE workflow_step_template (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    workflow_template_id UUID NOT NULL REFERENCES workflow_template(id) ON DELETE CASCADE,
    step_order INT NOT NULL,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    approval_rule VARCHAR(20) NOT NULL,
    required_count INT,
    sla_hours INT,
    is_optional BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE workflow_step_approver_template (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    step_template_id UUID NOT NULL REFERENCES workflow_step_template(id) ON DELETE CASCADE,
    approver_type VARCHAR(20) NOT NULL,
    approver_ref_id UUID,
    dynamic_key VARCHAR(100),
    is_mandatory BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);
