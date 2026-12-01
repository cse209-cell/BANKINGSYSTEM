
package com.banking.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    private String accountNumber;
    private double balance;
    private String branch;
    private Customer customer;

    private List<Transaction> transactions =
            new ArrayList<>();

    public Account(String accountNumber, double balance,
                   String branch, Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException(
                "Customer is required");
        }

        if (balance < 0) {
            throw new IllegalArgumentException(
                "Balance cannot be negative");
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
        this.customer = customer;

        customer.addAccount(this);
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit must be greater than zero");
        }

        balance += amount;

        transactions.add(
            new Transaction("DEPOSIT", amount));
    }

    public void withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException(
                "Invalid withdrawal amount");
        }

        balance -= amount;

        transactions.add(
            new Transaction("WITHDRAWAL", amount));
    }

    protected void addInterestTransaction(double amount) {
        transactions.add(
            new Transaction("INTEREST", amount));
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getBranch() {
        return branch;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public abstract String getAccountType();
}

