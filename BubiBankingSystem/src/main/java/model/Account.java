package model;

public abstract class Account {
    protected int id;
    protected double balance;

    public Account() {
        this.balance = 0.0;
    }

    public Account(int id) {
        this.id = id;
        this.balance = 0.0;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public abstract boolean withdraw(double amount);

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
}
