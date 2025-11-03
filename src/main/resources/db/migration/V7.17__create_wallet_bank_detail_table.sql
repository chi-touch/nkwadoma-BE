CREATE TABLE IF NOT EXISTS wallet_bank_detail_entity(
    id VARCHAR(255) PRIMARY KEY,
    wallet_id VARCHAR(255) NOT NULL,
    bank_detail_id VARCHAR(255) NOT NULL,
    date_linked TIMESTAMP,


    CONSTRAINT fk_wallet_bank_detail_wallet
    FOREIGN KEY (wallet_id) REFERENCES wallet_entity(wallet_id) ON DELETE CASCADE,

    CONSTRAINT fk_wallet_bank_detail_bank_detail
    FOREIGN KEY (bank_detail_id) REFERENCES bank_detail_entity(id) ON DELETE RESTRICT,

    CONSTRAINT uq_wallet_bank_detail_unique_pair
    UNIQUE (wallet_id, bank_detail_id)
);


CREATE INDEX idx_wallet_bank_detail_wallet_id ON wallet_bank_detail_entity(wallet_id);
CREATE INDEX idx_wallet_bank_detail_bank_detail_id ON wallet_bank_detail_entity(bank_detail_id);



