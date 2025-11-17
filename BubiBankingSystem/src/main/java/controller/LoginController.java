package controller;

import model.BankSystem;
import model.Customer;
import view.AccountView;
import javafx.stage.Stage;

public class LoginController {
    private BankSystem bank;

    public LoginController(BankSystem bank) {
        this.bank = bank;
    }

    public void handleLogin(String username, String password, Stage loginStage) {
        Customer customer = bank.login(username, password);
        if (customer != null && customer.getAccounts().size() > 0) {
            loginStage.close();
            AccountController accCtrl = new AccountController(customer.getAccounts().get(0), customer.getUsername());
            new AccountView(accCtrl).start(new Stage());
        } else {
            System.out.println("Login failed: Invalid credentials or no account");
            // Later: show alert
        }
    }
}
