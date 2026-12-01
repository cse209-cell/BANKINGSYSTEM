
package com.banking.model;

public class SavingsAccount extends Account
        implements InterestBearing {

    private static final double INTEREST_RATE = 0.0005;

    public SavingsAccount(String accountNumber,
                          double balance,
                          String branch,
                          Customer customer) {

        super(accountNumber, balance, branch, customer);
    }

    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException(
            "Savings accounts do not allow withdrawals");
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }

    @Override
    public void applyInterest() {

        double interest = calculateInterest();

        setBalance(getBalance() + interest);

        addInterestTransaction(interest);
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}

