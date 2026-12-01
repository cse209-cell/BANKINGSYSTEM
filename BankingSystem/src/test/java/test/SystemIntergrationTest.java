package test;

import database.DatabaseConnection;
import dao.CustomerDAO;
import dao.AccountDAO;

public class SystemIntegrationTest {
    
    public static void main(String[] args) {
        System.out.println("=== STARTING SYSTEM INTEGRATION TEST ===");

        // 1. Initialize Database & Tables
        DatabaseConnection.initializeDatabase();

        // 2. Instantiate DAOs
        CustomerDAO customerDAO = new CustomerDAO();
        AccountDAO accountDAO = new AccountDAO();

        // 3. Test Step 1: Insert a Test Customer
        System.out.println("\n[Test 1] Registering a new customer...");
        String testFirst = "Integration";
        String testSurname = "Tester";
        String testAddress = "Plot 999, Test City";
        customerDAO.addCustomer(testFirst, testSurname, testAddress);

        // 4. Test Step 2: Open an Account Linked to the Customer
        System.out.println("\n[Test 2] Opening an account for the customer...");
        String testAccNum = "INV-9999";
        double initialBalance = 5000.00;
        String branch = "Main Test Branch";
        String accountType = "InvestmentAccount";
        int assignedCustomerId = 1; // Assuming customer ID 1

        accountDAO.addAccount(testAccNum, initialBalance, branch, accountType, assignedCustomerId);

        // 5. Test Step 3: Perform a Transaction / Update Balance
        System.out.println("\n[Test 3] Simulating a balance update (Deposit/Withdrawal)...");
        double updatedBalance = 7500.50;
        accountDAO.updateBalance(testAccNum, updatedBalance);

        // 6. Test Step 4: Verify Data Retrieval
        System.out.println("\n[Test 4] Verifying customer details retrieval from database...");
        String[] retrievedCustomer = customerDAO.getCustomer(assignedCustomerId);
        
        if (retrievedCustomer != null) {
            System.out.println("Customer found: " + retrievedCustomer[0] + " " + retrievedCustomer[1]);
            System.out.println("Address: " + retrievedCustomer[2]);
            System.out.println("=== INTEGRATION TEST PASSED SUCCESSFULLY ===");
        } else {
            System.out.println("=== INTEGRATION TEST FAILED: Customer not found ===");
        }
    }
}
```[cite: 8]

---

### How to Run and Document Your Test for the Report
1. **Run the Test:** In your Codespace terminal, compile and run your test file:
   ```bash
   javac -cp ".:sqlite-jdbc.jar" src/main/java/**/*.java
   java -cp "src/main/java" test.SystemIntegrationTest