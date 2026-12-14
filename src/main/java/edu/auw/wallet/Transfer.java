
package edu.auw.wallet;

public class Transfer extends WalletActivity {

    private static final long serialVersionUID = 1L;

    private String transferId;
    private Wallet sender;
    private Wallet receiver;
    private double amount;

    public Transfer(String transferId, Wallet sender,
                    Wallet receiver, double amount) {

        if (sender == null || receiver == null) {
            throw new IllegalArgumentException(
                "Sender and receiver wallets are required."
            );
        }

        if (sender == receiver) {
            throw new IllegalArgumentException(
                "Cannot transfer to the same wallet."
            );
        }

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Transfer amount must be greater than zero."
            );
        }

        if (amount > sender.getBalance()) {
            throw new IllegalArgumentException(
                "Insufficient balance."
            );
        }

        this.transferId = transferId;
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;

        sender.withdraw(amount);
        receiver.deposit(amount);
    }

    public String getTransferId() {
        return transferId;
    }

    public Wallet getSender() {
        return sender;
    }

    public Wallet getReceiver() {
        return receiver;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public void displayInfo() {
        System.out.println("Transfer ID: " + transferId);
        System.out.println("From: " + sender.getWalletId());
        System.out.println("To: " + receiver.getWalletId());
        System.out.println("Amount: " + amount);
    }

    public void displayTransfer() {
        displayInfo();
    }
}
