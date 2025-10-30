ALTER TABLE loan_disbursement_rule_entity
ADD COLUMN IF NOT EXISTS activation_status VARCHAR(50);
