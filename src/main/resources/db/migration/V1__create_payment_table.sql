CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE payment (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    amount DECIMAL(19,4) NOT NULL,
    payer VARCHAR(20) NOT NULL,
    payee VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    last_modified_date TIMESTAMP NOT NULL
);
