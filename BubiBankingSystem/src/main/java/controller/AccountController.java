package controller;

import model.Account;

public class AccountController {
    private Account account;
    private String customerName;

    public AccountController(Account account, String customerName) {
        this.account = account;
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return account.getBalance();
    }

    public void deposit(String amountText) {
        try {
            double amount = Double.parseDouble(amountText);
            if (amount > 0) {
                account.deposit(amount);
                System.out.println("Deposited: P" + amount);
            }
        } catch (Exception e) {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(String amountText) {
        try {
            double amount = Double.parseDouble(amountText);
            if (account.withdraw(amount)) {
                System.out.println("Withdrew: P" + amount);
            } else {
                System.out.println("Insufficient funds or invalid amount");
            }
        } catch (Exception e) {
            System.out.println("Invalid amount");
        }
    }
}
