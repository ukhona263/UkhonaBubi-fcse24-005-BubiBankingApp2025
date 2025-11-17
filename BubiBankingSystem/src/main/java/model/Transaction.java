package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private int id;
    private int accountId;
    private String type; // "DEPOSIT", "WITHDRAW", "TRANSFER"
    private double amount;
    private LocalDateTime timestamp;

    public Transaction(int id, int accountId, String type, double amount) {
        this.id = id;
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("%s | P%.2f | %s",
            timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
            amount, type);
    }

    // Getters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }

    // ADD THIS METHOD TO Transaction.java
public int getAccountId() {
    return accountId;
}
}
