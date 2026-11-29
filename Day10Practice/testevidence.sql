USE BankGuard;

INSERT INTO accounts
    (account_id, account_holder, account_type, balance, last_txn_date)
VALUES
    (1, 'Arun', 'SAVINGS', 1000.00, NULL),
    (2, 'Bala', 'SAVINGS', 1000.00, NULL),
    (3, 'Charan', 'SAVINGS', 100.00, NULL),
    (4, 'Deepak', 'CURRENT', 1000.00, NULL),
    (5, 'Elan', 'SAVINGS', 1000.00, NULL);

-- AFTER INSERT test
INSERT INTO account_transaction
    (account_id, txn_amount, txn_type, txn_date)
VALUES
    (1, 500.00, 'DEPOSIT', '2026-11-28');

-- AFTER UPDATE test
UPDATE account_transaction
SET txn_amount = 700.00
WHERE txn_id = 1;

-- AFTER DELETE test
DELETE FROM account_transaction
WHERE txn_id = 1;

-- Verify the audit records
SELECT * FROM audit_log ORDER BY audit_id;

-- Verify that the last transaction date is maintained
INSERT INTO account_transaction
    (account_id, txn_amount, txn_type, txn_date)
VALUES
    (1, 300.00, 'DEPOSIT', '2026-11-28'),
    (1, 400.00, 'WITHDRAWAL', '2026-11-29');

UPDATE account_transaction
SET txn_date = '2026-11-30'
WHERE txn_id = 2;

SELECT account_id, last_txn_date
FROM accounts
WHERE account_id = 1;

DELETE FROM account_transaction
WHERE txn_id = 2;

SELECT account_id, last_txn_date
FROM accounts
WHERE account_id = 1;

-- BEFORE UPDATE test: this statement must be rejected
-- Run separately to view the trigger error.
-- UPDATE accounts SET balance = -500.00 WHERE account_id = 1;

-- Five-account batch update test.
-- Account 3 has only 100.00, so subtracting 200.00 violates the rule.
-- The failed UPDATE statement is atomic for InnoDB: none of its five
-- rows are changed. The handler rolls back the transaction.

DELIMITER //

CREATE PROCEDURE test_five_account_update()
BEGIN
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SELECT 'Update rejected; all five account balances remain unchanged.'
            AS result;
    END;

    START TRANSACTION;

    UPDATE accounts
    SET balance = balance - 200.00
    WHERE account_id BETWEEN 1 AND 5;

    COMMIT;

    SELECT 'All five account balances were updated.'
        AS result;
END //

DELIMITER ;

CALL test_five_account_update();

-- Verify all five balances after the batch test
SELECT account_id, account_holder, balance
FROM accounts
ORDER BY account_id;

-- Final evidence
SELECT * FROM accounts ORDER BY account_id;
SELECT * FROM account_transaction ORDER BY txn_id;
SELECT * FROM audit_log ORDER BY audit_id;
SHOW TRIGGERS;

