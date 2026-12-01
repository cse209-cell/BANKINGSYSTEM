
package com.banking.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:sqlite:banking.db";

    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {

        String customerTable =
            "CREATE TABLE IF NOT EXISTS customers (" +
            "customer_id TEXT PRIMARY KEY," +
            "first_name TEXT NOT NULL," +
            "surname TEXT NOT NULL," +
            "address TEXT NOT NULL," +
            "phone_number TEXT NOT NULL," +
            "employed INTEGER NOT NULL," +
            "company_name TEXT," +
            "company_address TEXT" +
            ")";

        String accountTable =
            "CREATE TABLE IF NOT EXISTS accounts (" +
            "account_number TEXT PRIMARY KEY," +
            "customer_id TEXT NOT NULL," +
            "account_type TEXT NOT NULL," +
            "balance REAL NOT NULL," +
            "branch TEXT NOT NULL," +
            "FOREIGN KEY(customer_id) " +
            "REFERENCES customers(customer_id)" +
            ")";

        String transactionTable =
            "CREATE TABLE IF NOT EXISTS transactions (" +
            "transaction_id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "account_number TEXT NOT NULL," +
            "transaction_type TEXT NOT NULL," +
            "amount REAL NOT NULL," +
            "transaction_date TEXT NOT NULL," +
            "FOREIGN KEY(account_number) " +
            "REFERENCES accounts(account_number)" +
            ")";

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute("PRAGMA foreign_keys = ON");

            statement.execute(customerTable);
            statement.execute(accountTable);
            statement.execute(transactionTable);

            System.out.println(
                "Database tables created successfully!"
            );

        } catch (SQLException e) {

            System.out.println(
                "Database error: " + e.getMessage()
            );
        }
    }
}
