package model;

import java.util.List;

public class Authentication {
    private BankSystem bank;

    public Authentication(BankSystem bank) {
        this.bank = bank;
    }

    public boolean login(String username, String password) {
        Customer customer = bank.login(username, password);
        return customer != null;
    }

    public List<Customer> getAllCustomers() {
        // Placeholder - not used in core logic
        return List.of();
    }
}
