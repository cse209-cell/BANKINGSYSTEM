
package com.banking.model;

public class ChequeAccount extends Account {

    public ChequeAccount(String accountNumber,
                         double balance,
                         String branch,
                         Customer customer) {

        super(accountNumber,
              validateCustomer(balance, customer),
              branch, customer);
    }

    private static double validateCustomer(
            double balance, Customer customer) {

        if (customer == null || !customer.isEmployed()) {
            throw new IllegalArgumentException(
                "Customer must be employed");
        }

        if (customer.getCompanyName() == null ||
            customer.getCompanyName().trim().isEmpty() ||
            customer.getCompanyAddress() == null ||
            customer.getCompanyAddress().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Company information is required");
        }

        return balance;
    }

    @Override
    public String getAccountType() {
        return "Cheque Account";
    }
}
