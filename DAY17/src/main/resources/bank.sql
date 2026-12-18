
CREATE DATABASE IF NOT EXISTS bankdb;

USE bankdb;

CREATE TABLE IF NOT EXISTS accounts (
                                        account_id BIGINT PRIMARY KEY,
                                        account_holder VARCHAR(100),
    balance DECIMAL(15,2) NOT NULL
    );

INSERT INTO accounts VALUES
                         (101, 'Rohan', 10000.00),
                         (102, 'Rahul', 5000.00)
    ON DUPLICATE KEY UPDATE
                         account_holder = VALUES(account_holder);

DROP PROCEDURE IF EXISTS transfer_money;

DELIMITER //

CREATE PROCEDURE transfer_money(
    IN p_from_account BIGINT,
    IN p_to_account BIGINT,
    IN p_amount DECIMAL(15,2)
)
BEGIN
    IF p_amount <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid transfer amount';
END IF;

    IF p_from_account = p_to_account THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Same account transfer not allowed';
END IF;

UPDATE accounts
SET balance = balance - p_amount
WHERE account_id = p_from_account
  AND balance >= p_amount;

IF ROW_COUNT() = 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Insufficient balance or source account not found';
END IF;

UPDATE accounts
SET balance = balance + p_amount
WHERE account_id = p_to_account;

IF ROW_COUNT() = 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Destination account not found';
END IF;
END //

DELIMITER ;

SELECT * FROM accounts;
