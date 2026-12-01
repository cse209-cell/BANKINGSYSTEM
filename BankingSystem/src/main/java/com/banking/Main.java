package main;

import database.DatabaseConnection;
import dao.CustomerDAO;
import dao.AccountDAO;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize Database and Tables
        DatabaseConnection.initializeDatabase();

        // 2. Instantiate Data Access Objects
        CustomerDAO customerDAO = new CustomerDAO();
        AccountDAO accountDAO = new AccountDAO();

        // 3. Insert 10 Sample Records
        loadSampleData(customerDAO, accountDAO);

        System.out.println("System ready with sample data!");
    }

    private static void loadSampleData(CustomerDAO customerDAO, AccountDAO customerAccountDAO) {
        System.out.println("Inserting 10 sample records...");

        // 10 Sample Customers and Accounts
        String[][] sampleData = {
            {"Alice", "Smith", "Plot 123, Gaborone", "SAV-1001", "2500.00", "CBD Branch", "SavingsAccount"},
            {"Bob", "Johnson", "Plot 456, Francistown", "INV-1002", "12000.00", "Mall Branch", "InvestmentAccount"},
            {"Charlie", "Brown", "Plot 789, Maun", "CHQ-1003", "5400.50", "River Walk", "ChequeAccount"},
            {"Diana", "Prince", "Plot 321, Gaborone", "SAV-1004", "3100.00", "CBD Branch", "SavingsAccount"},
            {"Ethan", "Hunt", "Plot 654, Ghanzi", "INV-1005", "15000.00", "North Branch", "InvestmentAccount"},
            {"Fiona", "Gallagher", "Plot 987, Kasane", "CHQ-1006", "7800.00", "Border Branch", "ChequeAccount"},
            {"George", "Clooney", "Plot 111, Lobatse", "SAV-1007", "4500.00", "South Branch", "SavingsAccount"},
            {"Hannah", "Abbott", "Plot 222, Palapye", "INV-1008", "9500.00", "Central Branch", "InvestmentAccount"},
            {"Ian", "Malcolm", "Plot 333, Selebi-Phikwe", "CHQ-1009", "6200.00", "East Branch", "ChequeAccount"},
            {"Julia", "Roberts", "Plot 444, Ramotswa", "SAV-1010", "1500.00", "West Branch", "SavingsAccount"}
        };

        for (int i = 0; i < sampleData.length; i++) {
            String[] data = sampleData[i];
            int customerId = i + 1; // ID 1 to 10
            
            // Insert Customer
            customerDAO.addCustomer(data[0], data[1], data[2]);
            
            // Insert Account linked to Customer
            customerAccountDAO.addAccount(data[3], Double.parseDouble(data[4]), data[5], data[6], customerId);
        }

        System.out.println("10 sample records successfully loaded.");
    }
}
