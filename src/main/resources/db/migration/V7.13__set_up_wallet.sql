CREATE TABLE IF NOT EXISTS wallet_entity(
    wallet_id VARCHAR(255) PRIMARY KEY,
    identity VARCHAR(255) ,
    account_id VARCHAR(255),
    account_number VARCHAR(255),
    created_at TIMESTAMP,
    customer_id VARCHAR(255),
    bank_name VARCHAR(255),
    created_for VARCHAR(255),
    provider_id VARCHAR(255),
    operations TEXT[],
    currencies TEXT[],
    connect_id VARCHAR(255),
    balance DECIMAL(19,2)
)

