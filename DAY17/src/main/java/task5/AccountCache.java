
package task5;

import task3.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.concurrent.ConcurrentHashMap;

public class AccountCache {

    private ConcurrentHashMap<Long, BigDecimal> cache =
            new ConcurrentHashMap<>();

    public BigDecimal getBalance(long accountId) throws SQLException {

        BigDecimal balance = cache.get(accountId);

        if (balance == null) {

            String sql =
                    "SELECT balance FROM accounts WHERE account_id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setLong(1, accountId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        balance = rs.getBigDecimal("balance");

                        cache.putIfAbsent(accountId, balance);

                        balance = cache.get(accountId);

                    } else {
                        throw new SQLException("Account not found");
                    }
                }
            }
        }

        return balance;
    }

    public static void main(String[] args) {

        AccountCache accountCache = new AccountCache();

        for (int i = 0; i < 5; i++) {

            Thread thread = new Thread(() -> {

                try {

                    BigDecimal balance =
                            accountCache.getBalance(101);

                    System.out.println("Account 101 Balance: " + balance);

                } catch (SQLException e) {

                    System.out.println(e.getMessage());
                }
            });

            thread.start();
        }
    }
}
