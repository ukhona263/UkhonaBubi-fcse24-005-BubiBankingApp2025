package model;

public class ChequeAccount extends Account {
    private double overdraftLimit = 1000.0;

    public ChequeAccount() { super(); }
    public ChequeAccount(int id) { super(id); }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance + overdraftLimit) >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
