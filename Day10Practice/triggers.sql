CREATE DATABASE IF NOT EXISTS BankGuard;
USE BankGuard;

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50),
    account_type VARCHAR(20),
    balance DECIMAL(10,2),
    last_txn_date DATE,
    CONSTRAINT chk_savings_balance
        CHECK (account_type <> 'SAVINGS' OR balance >= 0)
) ENGINE = InnoDB;

CREATE TABLE account_transaction (
    txn_id INT PRIMARY KEY AUTO_INCREMENT,
    account_id INT,
    txn_amount DECIMAL(10,2),
    txn_type VARCHAR(20),
    txn_date DATE,
    FOREIGN KEY (account_id) REFERENCES accounts(account_id)
) ENGINE = InnoDB;

CREATE TABLE audit_log (
    audit_id INT PRIMARY KEY AUTO_INCREMENT,
    txn_id INT,
    action_type VARCHAR(20),
    old_amount DECIMAL(10,2),
    new_amount DECIMAL(10,2),
    action_date DATETIME
) ENGINE = InnoDB;

DELIMITER //

CREATE TRIGGER after_transaction_insert
AFTER INSERT ON account_transaction
FOR EACH ROW
BEGIN
    INSERT INTO audit_log
        (txn_id, action_type, old_amount, new_amount, action_date)
    VALUES
        (NEW.txn_id, 'INSERT', NULL, NEW.txn_amount, NOW());

    UPDATE accounts
    SET last_txn_date = (
        SELECT MAX(txn_date)
        FROM account_transaction
        WHERE account_id = NEW.account_id
    )
    WHERE account_id = NEW.account_id;
END //

CREATE TRIGGER after_transaction_update
AFTER UPDATE ON account_transaction
FOR EACH ROW
BEGIN
    INSERT INTO audit_log
        (txn_id, action_type, old_amount, new_amount, action_date)
    VALUES
        (NEW.txn_id, 'UPDATE', OLD.txn_amount, NEW.txn_amount, NOW());

    UPDATE accounts
    SET last_txn_date = (
        SELECT MAX(txn_date)
        FROM account_transaction
        WHERE account_id = NEW.account_id
    )
    WHERE account_id = NEW.account_id;

    IF OLD.account_id <> NEW.account_id THEN
        UPDATE accounts
        SET last_txn_date = (
            SELECT MAX(txn_date)
            FROM account_transaction
            WHERE account_id = OLD.account_id
        )
        WHERE account_id = OLD.account_id;
    END IF;
END //

CREATE TRIGGER after_transaction_delete
AFTER DELETE ON account_transaction
FOR EACH ROW
BEGIN
    INSERT INTO audit_log
        (txn_id, action_type, old_amount, new_amount, action_date)
    VALUES
        (OLD.txn_id, 'DELETE', OLD.txn_amount, NULL, NOW());

    UPDATE accounts
    SET last_txn_date = (
        SELECT MAX(txn_date)
        FROM account_transaction
        WHERE account_id = OLD.account_id
    )
    WHERE account_id = OLD.account_id;
END //

CREATE TRIGGER prevent_negative_savings_balance
BEFORE UPDATE ON accounts
FOR EACH ROW
BEGIN
    IF NEW.account_type = 'SAVINGS' AND NEW.balance < 0 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Savings balance cannot be negative';
    END IF;
END //

DELIMITER ;
