package model;

public class SavingsAccount extends Account {
    private double interestRate = 0.05;

    public SavingsAccount() { super(); }
    public SavingsAccount(int id) { super(id); }

    public void applyInterest() {
        balance += balance * interestRate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

