
package edu.auw.wallet;

import java.time.LocalDateTime;

public class Transaction extends WalletActivity {

    private static final long serialVersionUID = 1L;

    private String transactionId;
    private String transactionType;
    private double amount;
    private LocalDateTime date;

    public Transaction(String transactionId, String transactionType,
                       double amount) {

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    @Override
    public void displayInfo() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Type: " + transactionType);
        System.out.println("Amount: " + amount);
        System.out.println("Date: " + date);
    }

    public void displayTransaction() {
        displayInfo();
    }
}
