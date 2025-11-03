-- Create table: loanee_performance_report_entity
CREATE TABLE IF NOT EXISTS loanee_performance_report_entity (
    id VARCHAR(255) PRIMARY KEY,
    performance VARCHAR(255),
    date_added TIMESTAMP,
    loan_entity_id VARCHAR(255),
    CONSTRAINT fk_loan_entity
        FOREIGN KEY (loan_entity_id)
        REFERENCES loan_entity (id)
);
