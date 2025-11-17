package view;

import controller.AccountController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AccountView {
    private AccountController controller;

    public AccountView(AccountController controller) {
        this.controller = controller;
    }

    public void start(Stage stage) {
        stage.setTitle("Bubi Bank - Dashboard");

        Label welcome = new Label("Welcome, " + controller.getCustomerName());
        welcome.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label balance = new Label();
        balance.setStyle("-fx-font-size: 16px; -fx-text-fill: #1a5276;");
        updateBalance(balance);

        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");
        amountField.setMaxWidth(200);

        Button depositBtn = new Button("Deposit");
        depositBtn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white;");
        depositBtn.setOnAction(e -> {
            controller.deposit(amountField.getText());
            updateBalance(balance);
            amountField.clear();
        });

        Button withdrawBtn = new Button("Withdraw");
        withdrawBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        withdrawBtn.setOnAction(e -> {
            controller.withdraw(amountField.getText());
            updateBalance(balance);
            amountField.clear();
        });

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: #7f8c8d; -fx-text-fill: white;");
        logoutBtn.setOnAction(e -> stage.close());

        VBox root = new VBox(15, welcome, balance, amountField, depositBtn, withdrawBtn, logoutBtn);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #d5dbdb;");

        stage.setScene(new Scene(root, 380, 400));
        stage.show();
    }

    private void updateBalance(Label label) {
        label.setText("Balance: P" + String.format("%.2f", controller.getBalance()));
    }
}
