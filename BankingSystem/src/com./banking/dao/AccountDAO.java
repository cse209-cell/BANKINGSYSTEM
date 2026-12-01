
package com.bank.dao;

import com.bank.model.BankAccount;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AccountDAO {

    // Save an account
    public void addAccount(BankAccount account,
                           String customerId)
            throws SQLException {

        String sql = "INSERT INTO accounts "
                + "(account_number, balance, branch, "
                + "account_type, customer_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn =
                     DatabaseConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, account.getAccountNumber());
            ps.setBigDecimal(2, account.getBalance());
            ps.setString(3, account.getBranch());
            ps.setString(4, account.getAccountType());
            ps.setString(5, customerId);

            ps.executeUpdate();
        }
    }

    // Update account balance
    public void updateBalance(String accountNumber,
                              java.math.BigDecimal balance)
            throws SQLException {

        String sql = "UPDATE accounts SET balance = ? "
                + "WHERE account_number = ?";

        try (Connection conn =
                     DatabaseConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, balance);
            ps.setString(2, accountNumber);

            ps.executeUpdate();
        }
    }

    // Delete account
    public void deleteAccount(String accountNumber)
            throws SQLException {

        String sql = "DELETE FROM accounts "
                + "WHERE account_number = ?";

        try (Connection conn =
                     DatabaseConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            ps.executeUpdate();
        }
    }
}

package com.bank.dao;

import com.bank.model.BankAccount;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AccountDAO {

    // Save an account
    public void addAccount(BankAccount account,
                           String customerId)
            throws SQLException {

        String sql = "INSERT INTO accounts "
                + "(account_number, balance, branch, "
                + "account_type, customer_id) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn =
                     DatabaseConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, account.getAccountNumber());
            ps.setBigDecimal(2, account.getBalance());
            ps.setString(3, account.getBranch());
            ps.setString(4, account.getAccountType());
            ps.setString(5, customerId);

            ps.executeUpdate();
        }
    }

    // Update account balance
    public void updateBalance(String accountNumber,
                              java.math.BigDecimal balance)
            throws SQLException {

        String sql = "UPDATE accounts SET balance = ? "
                + "WHERE account_number = ?";

        try (Connection conn =
                     DatabaseConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, balance);
            ps.setString(2, accountNumber);

            ps.executeUpdate();
        }
    }

    // Delete account
    public void deleteAccount(String accountNumber)
            throws SQLException {

        String sql = "DELETE FROM accounts "
                + "WHERE account_number = ?";

        try (Connection conn =
                     DatabaseConnection.getConnection();
             PreparedStatement ps =
                     conn.prepareStatement(sql)) {

            ps.setString(1, accountNumber);
            ps.executeUpdate();
        }
    }
}
