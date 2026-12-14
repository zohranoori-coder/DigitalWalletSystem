
package edu.auw.wallet;

import java.io.Serializable;

public class Wallet implements Serializable {

    private static final long serialVersionUID = 1L;

    private String walletId;
    private User owner;
    private double balance;

    // Constructor
    public Wallet(String walletId, User owner) {
        this.walletId = walletId;
        this.owner = owner;
        this.balance = 0.0;
    }

    // Get wallet ID
    public String getWalletId() {
        return walletId;
    }

    // Get wallet owner
    public User getOwner() {
        return owner;
    }

    // Get balance
    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be greater than zero."
            );
        }

        balance += amount;

        System.out.println("Deposit successful!");
    }

    // Withdraw money
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance) {
            throw new IllegalArgumentException(
                "Insufficient wallet balance."
            );
        }

        balance -= amount;

        System.out.println("Withdrawal successful!");
    }

    // Display wallet information
    public void displayWallet() {

        System.out.println("Wallet ID: " + walletId);
        System.out.println("Owner: " + owner.getName());
        System.out.println("Balance: " + balance);
    }
}
