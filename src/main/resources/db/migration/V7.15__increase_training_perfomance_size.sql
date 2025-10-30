Alter TABLE cohort_loanee_entity
ALTER COLUMN training_performance TYPE VARCHAR(200);

ALTER TABLE loan_disbursement_rule_entity
ADD COLUMN IF NOT EXISTS activation_status VARCHAR(50);