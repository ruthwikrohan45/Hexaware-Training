
package task3;

import task4.BankTransferException;

import java.math.BigDecimal;
import java.sql.*;

public class TransferService {

    public void transfer(long fromAccount, long toAccount,
                         BigDecimal amount) throws SQLException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0
                || fromAccount == toAccount) {
            throw new IllegalArgumentException("Invalid transfer details");
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                String debitSQL =
                        "UPDATE accounts SET balance = balance - ? " +
                                "WHERE account_id = ? AND balance >= ?";

                String creditSQL =
                        "UPDATE accounts SET balance = balance + ? " +
                                "WHERE account_id = ?";

                try (PreparedStatement debit =
                             con.prepareStatement(debitSQL);

                     PreparedStatement credit =
                             con.prepareStatement(creditSQL)) {

                    debit.setBigDecimal(1, amount);
                    debit.setLong(2, fromAccount);
                    debit.setBigDecimal(3, amount);

                    int debitResult = debit.executeUpdate();

                    if (debitResult != 1) {
                        throw new SQLException(
                                "Insufficient balance or account not found");
                    }

                    credit.setBigDecimal(1, amount);
                    credit.setLong(2, toAccount);

                    int creditResult = credit.executeUpdate();

                    if (creditResult != 1) {
                        throw new SQLException("Destination account not found");
                    }
                }

                con.commit();

                System.out.println("Transfer Successful!");

            } catch (SQLException | RuntimeException e) {

                con.rollback();

                System.out.println("Transaction Failed!");
                System.out.println("Rollback Completed!");

                throw e;
            }
        }
    }

    public void transferUsingProcedure(long fromAccount,
                                       long toAccount,
                                       BigDecimal amount)
            throws BankTransferException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0
                || fromAccount == toAccount) {
            throw new IllegalArgumentException("Invalid transfer details");
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (CallableStatement cs =
                         con.prepareCall("{CALL transfer_money(?, ?, ?)}")) {

                cs.setLong(1, fromAccount);
                cs.setLong(2, toAccount);
                cs.setBigDecimal(3, amount);

                cs.execute();

                con.commit();

                System.out.println("Stored Procedure Transfer Successful!");

            } catch (SQLException e) {

                con.rollback();

                throw new BankTransferException(
                        "Transfer failed: " + e.getMessage(), e);
            }

        } catch (SQLException e) {

            throw new BankTransferException(
                    "Database error: " + e.getMessage(), e);
        }
    }

    public static void main(String[] args) {

        TransferService service = new TransferService();

        try {

            service.transfer(101, 102, new BigDecimal("1000.00"));

            service.transferUsingProcedure(
                    101, 102, new BigDecimal("500.00"));

            System.out.println("\nTesting Rollback");

            service.transferUsingProcedure(
                    101, 102, new BigDecimal("999999.00"));

        } catch (BankTransferException | SQLException e) {

            System.out.println(e.getMessage());

        }
    }
}
