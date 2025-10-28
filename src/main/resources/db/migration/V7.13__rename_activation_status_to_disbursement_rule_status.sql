-- ===============================================
-- Safe column rename for LoanDisbursementRuleEntity & DisbursementRuleEntity
-- Only renames if column activation_status exists
-- ===============================================

DO $$
BEGIN
    -- For loan_disbursement_rule_entity table
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'loan_disbursement_rule_entity'
          AND column_name = 'activation_status'
    ) THEN
        ALTER TABLE loan_disbursement_rule_entity
            RENAME COLUMN activation_status TO disbursement_rule_status;
    END IF;
END $$;

DO $$
BEGIN
    -- For disbursement_rule_entity table
    IF EXISTS (
        SELECT 1 FROM information_schema.columns
        WHERE table_name = 'disbursement_rule_entity'
          AND column_name = 'activation_status'
    ) THEN
        ALTER TABLE disbursement_rule_entity
            RENAME COLUMN activation_status TO disbursement_rule_status;
    END IF;
END $$;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM information_schema.columns
        WHERE table_name = 'portfolio_entity'
          AND column_name = 'obligor_loan_limit'
    ) THEN
        ALTER TABLE portfolio_entity
        ADD COLUMN obligor_loan_limit NUMERIC(19,2);
    END IF;
END $$;
