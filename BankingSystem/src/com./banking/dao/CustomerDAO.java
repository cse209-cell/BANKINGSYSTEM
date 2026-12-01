
package com.banking.dao;

import com.banking.database.DatabaseConnection;
import com.banking.model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerDAO {

    public void saveCustomer(Customer customer)
            throws SQLException {

        String sql =
            "INSERT INTO customers VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection =
                 DatabaseConnection.getConnection();

             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setString(
                1, customer.getCustomerId());

            statement.setString(
                2, customer.getFirstName());

            statement.setString(
                3, customer.getSurname());

            statement.setString(
                4, customer.getAddress());

            statement.setString(
                5, customer.getPhoneNumber());

            statement.setInt(
                6, customer.isEmployed() ? 1 : 0);

            statement.setString(
                7, customer.getCompanyName());

            statement.setString(
                8, customer.getCompanyAddress());

            statement.executeUpdate();
        }
    }

    public Customer findCustomer(String customerId)
            throws SQLException {

        String sql =
            "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection connection =
                 DatabaseConnection.getConnection();

             PreparedStatement statement =
                 connection.prepareStatement(sql)) {

            statement.setString(1, customerId);

            try (ResultSet result =
                     statement.executeQuery()) {

                if (result.next()) {

                    return new Customer(
                        result.getString("customer_id"),
                        result.getString("first_name"),
                        result.getString("surname"),
                        result.getString("address"),
                        result.getString("phone_number"),
                        result.getInt("employed") == 1,
                        result.getString("company_name"),
                        result.getString("company_address")
                    );
                }
            }
        }

        return null;
    }
}
