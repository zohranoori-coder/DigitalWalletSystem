
package edu.auw.wallet;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class WalletApplication extends Application {

    private WalletSystem system;
    private Label message;

    @Override
    public void start(Stage stage) {

        system = FileHandler.loadData();

        Label title = new Label("DIGITAL WALLET MANAGEMENT");
        title.setStyle(
            "-fx-font-size: 24px; -fx-font-weight: bold;"
        );

        message = new Label("Welcome! Select an operation.");
        message.setStyle("-fx-font-size: 14px;");

        Button addUser = new Button("Create User");
        Button addWallet = new Button("Create Wallet");
        Button deposit = new Button("Deposit Money");
        Button withdraw = new Button("Withdraw Money");
        Button transfer = new Button("Transfer Money");
        Button balance = new Button("Check Balance");
        Button history = new Button("Transaction History");
        Button wallets = new Button("View All Wallets");
        Button save = new Button("Save Data");
        Button exit = new Button("Exit");

        addUser.setMaxWidth(Double.MAX_VALUE);
        addWallet.setMaxWidth(Double.MAX_VALUE);
        deposit.setMaxWidth(Double.MAX_VALUE);
        withdraw.setMaxWidth(Double.MAX_VALUE);
        transfer.setMaxWidth(Double.MAX_VALUE);
        balance.setMaxWidth(Double.MAX_VALUE);
        history.setMaxWidth(Double.MAX_VALUE);
        wallets.setMaxWidth(Double.MAX_VALUE);
        save.setMaxWidth(Double.MAX_VALUE);
        exit.setMaxWidth(Double.MAX_VALUE);

        addUser.setOnAction(e -> createUser());
        addWallet.setOnAction(e -> createWallet());
        deposit.setOnAction(e -> depositMoney());
        withdraw.setOnAction(e -> withdrawMoney());
        transfer.setOnAction(e -> transferMoney());
        balance.setOnAction(e -> checkBalance());
        history.setOnAction(e -> showHistory());
        wallets.setOnAction(e -> showWallets());

        save.setOnAction(e -> {
            FileHandler.saveData(system);
            message.setText("Wallet data saved successfully!");
        });

        exit.setOnAction(e -> {
            FileHandler.saveData(system);
            stage.close();
        });

        VBox buttons = new VBox(
            12,
            addUser,
            addWallet,
            deposit,
            withdraw,
            transfer,
            balance,
            history,
            wallets,
            save,
            exit
        );

        buttons.setAlignment(Pos.CENTER);
        buttons.setPadding(new Insets(20));

        VBox root = new VBox(20, title, buttons, message);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));
        root.setStyle("-fx-background-color: #f0f4f8;");

        Scene scene = new Scene(root, 500, 700);

        stage.setTitle("Digital Wallet Management System");
        stage.setScene(scene);
        stage.show();
    }

    private void createUser() {

        TextField id = new TextField();
        TextField name = new TextField();
        TextField email = new TextField();

        VBox form = new VBox(
            10,
            new Label("User ID:"), id,
            new Label("Name:"), name,
            new Label("Email:"), email
        );

        if (showForm("Create User", form)) {
            try {
                system.addUser(
                    new User(id.getText(), name.getText(), email.getText())
                );
                message.setText("User created successfully!");
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    private void createWallet() {

        TextField userId = new TextField();
        TextField walletId = new TextField();

        VBox form = new VBox(
            10,
            new Label("Owner User ID:"), userId,
            new Label("Wallet ID:"), walletId
        );

        if (showForm("Create Wallet", form)) {
            try {
                User owner = system.findUser(userId.getText());

                if (owner == null) {
                    throw new WalletException("User not found.");
                }

                system.addWallet(new Wallet(walletId.getText(), owner));
                message.setText("Wallet created successfully!");
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    private void depositMoney() {
        moneyOperation("Deposit Money", true);
    }

    private void withdrawMoney() {
        moneyOperation("Withdraw Money", false);
    }

    private void moneyOperation(String title, boolean deposit) {

        TextField walletId = new TextField();
        TextField amount = new TextField();

        VBox form = new VBox(
            10,
            new Label("Wallet ID:"), walletId,
            new Label("Amount:"), amount
        );

        if (showForm(title, form)) {
            try {
                double value = Double.parseDouble(amount.getText());

                if (deposit) {
                    system.deposit(walletId.getText(), value);
                } else {
                    system.withdraw(walletId.getText(), value);
                }

                message.setText(title + " completed successfully!");
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    private void transferMoney() {

        TextField sender = new TextField();
        TextField receiver = new TextField();
        TextField amount = new TextField();

        VBox form = new VBox(
            10,
            new Label("Sender Wallet ID:"), sender,
            new Label("Receiver Wallet ID:"), receiver,
            new Label("Amount:"), amount
        );

        if (showForm("Transfer Money", form)) {
            try {
                double value = Double.parseDouble(amount.getText());

                system.transfer(
                    sender.getText(),
                    receiver.getText(),
                    value
                );

                message.setText("Transfer completed successfully!");
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    private void checkBalance() {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Check Balance");
        dialog.setHeaderText("Enter Wallet ID:");

        dialog.showAndWait().ifPresent(id -> {
            Wallet wallet = system.findWallet(id);

            if (wallet == null) {
                showError("Wallet not found.");
            } else {
                showInfo(
                    "Current Balance: " + wallet.getBalance()
                );
            }
        });
    }

    private void showHistory() {

        TextArea area = new TextArea();
        area.setEditable(false);

        area.setText("Transaction history is displayed in the Eclipse Console.\n");

        system.displayTransactions();

        showInfo(area.getText());
    }

    private void showWallets() {

        system.displayAllWallets();

        showInfo(
            "Wallet information has been displayed in the Eclipse Console."
        );
    }

    private boolean showForm(String title, VBox form) {

        Dialog<ButtonType> dialog = new Dialog<>();

        dialog.setTitle(title);
        dialog.getDialogPane().setContent(form);

        dialog.getDialogPane().getButtonTypes().addAll(
            ButtonType.OK,
            ButtonType.CANCEL
        );

        return dialog.showAndWait().orElse(ButtonType.CANCEL)
            == ButtonType.OK;
    }

    private void showInfo(String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Digital Wallet");
        alert.setHeaderText(null);
        alert.setContentText(text);
        alert.showAndWait();
    }

    private void showError(String text) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Operation failed");
        alert.setContentText(text);
        alert.showAndWait();

        message.setText("Error: " + text);
    }

    @Override
    public void stop() {
        if (system != null) {
            FileHandler.saveData(system);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
