
CREATE TABLE IF NOT EXISTS customers (
    customer_id VARCHAR(20) PRIMARY KEY,
    first_name VARCHAR(50),
    surname VARCHAR(50),
    address VARCHAR(150),
    phone_number VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS accounts (
    account_number VARCHAR(20) PRIMARY KEY,
    balance DECIMAL(15,2),
    branch VARCHAR(100),
    account_type VARCHAR(30),
    customer_id VARCHAR(20),
    company_name VARCHAR(100),
    company_address VARCHAR(150),
    FOREIGN KEY (customer_id)
        REFERENCES customers(customer_id)
);

CREATE TABLE IF NOT EXISTS transactions (
    transaction_id VARCHAR(30) PRIMARY KEY,
    transaction_type VARCHAR(30),
    amount DECIMAL(15,2),
    transaction_date TIMESTAMP,
    account_number VARCHAR(20),
    FOREIGN KEY (account_number)
        REFERENCES accounts(account_number)
);
