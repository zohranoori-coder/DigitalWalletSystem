
package edu.auw.wallet;

import java.io.Serializable;
import java.util.ArrayList;

public class WalletSystem implements Serializable {

    private static final long serialVersionUID = 1L;

    private GenericRegistry<User> users;
    private GenericRegistry<Wallet> wallets;
    private ArrayList<WalletActivity> transactions;

    public WalletSystem() {
        users = new GenericRegistry<>();
        wallets = new GenericRegistry<>();
        transactions = new ArrayList<>();
    }

    public void addUser(User user) throws WalletException {

        if (user == null) {
            throw new WalletException("User cannot be empty.");
        }

        if (user.getUserId() == null ||
            user.getUserId().isBlank()) {
            throw new WalletException("User ID is required.");
        }

        if (findUser(user.getUserId()) != null) {
            throw new WalletException("User ID already exists.");
        }

        users.add(user.getUserId(), user);

        System.out.println("User created successfully!");
    }

    public void addWallet(Wallet wallet) throws WalletException {

        if (wallet == null) {
            throw new WalletException("Wallet cannot be empty.");
        }

        if (wallet.getOwner() == null ||
            findUser(wallet.getOwner().getUserId()) == null) {
            throw new WalletException("User not found.");
        }

        if (wallet.getWalletId() == null ||
            wallet.getWalletId().isBlank()) {
            throw new WalletException("Wallet ID is required.");
        }

        if (findWallet(wallet.getWalletId()) != null) {
            throw new WalletException("Wallet ID already exists.");
        }

        wallets.add(wallet.getWalletId(), wallet);

        System.out.println("Wallet created successfully!");
    }

    public User findUser(String userId) {
        return users.find(userId);
    }

    public Wallet findWallet(String walletId) {
        return wallets.find(walletId);
    }

    public void deposit(String walletId, double amount)
            throws WalletException {

        Wallet wallet = findWallet(walletId);

        if (wallet == null) {
            throw new WalletException("Wallet not found.");
        }

        if (amount <= 0) {
            throw new WalletException(
                "Deposit amount must be greater than zero."
            );
        }

        wallet.deposit(amount);

        Transaction transaction = new Transaction(
            "T" + (transactions.size() + 1),
            "DEPOSIT",
            amount
        );

        transactions.add(transaction);
    }

    public void withdraw(String walletId, double amount)
            throws WalletException {

        Wallet wallet = findWallet(walletId);

        if (wallet == null) {
            throw new WalletException("Wallet not found.");
        }

        if (amount <= 0) {
            throw new WalletException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > wallet.getBalance()) {
            throw new WalletException("Insufficient wallet balance.");
        }

        wallet.withdraw(amount);

        Transaction transaction = new Transaction(
            "T" + (transactions.size() + 1),
            "WITHDRAWAL",
            amount
        );

        transactions.add(transaction);
    }

    public void transfer(String senderId, String receiverId,
                         double amount) throws WalletException {

        Wallet sender = findWallet(senderId);
        Wallet receiver = findWallet(receiverId);

        if (sender == null || receiver == null) {
            throw new WalletException("Invalid wallet ID.");
        }

        if (sender == receiver) {
            throw new WalletException(
                "Cannot transfer to the same wallet."
            );
        }

        if (amount <= 0) {
            throw new WalletException(
                "Transfer amount must be greater than zero."
            );
        }

        if (amount > sender.getBalance()) {
            throw new WalletException("Insufficient balance.");
        }

        Transfer transfer = new Transfer(
            "T" + (transactions.size() + 1),
            sender,
            receiver,
            amount
        );

        transactions.add(transfer);

        System.out.println("Transfer completed successfully!");
    }

    public void displayAllWallets() {

        for (Wallet wallet : wallets.getAll()) {
            wallet.displayWallet();
            System.out.println("------------------");
        }
    }

    public void displayTransactions() {

        for (WalletActivity activity : transactions) {

            activity.displayInfo();

            System.out.println("------------------");
        }
    }
}
