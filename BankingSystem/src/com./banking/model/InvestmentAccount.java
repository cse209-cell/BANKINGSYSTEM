
package com.banking.model;

public class InvestmentAccount extends Account
        implements InterestBearing {

    private static final double INTEREST_RATE = 0.05;

    public InvestmentAccount(String accountNumber,
                             double initialDeposit,
                             String branch,
                             Customer customer) {

        super(accountNumber,
              validateDeposit(initialDeposit),
              branch, customer);
    }

    private static double validateDeposit(double amount) {

        if (amount < 500) {
            throw new IllegalArgumentException(
                "Minimum deposit is BWP 500");
        }

        return amount;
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
        return "Investment Account";
    }
}
