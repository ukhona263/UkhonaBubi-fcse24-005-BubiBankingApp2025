package model;

import dao.CustomerDAO;
import dao.AccountDAO;
import dao.DatabaseManager;
import java.util.*;

public class BankSystem {
    private Map<String, Customer> customers = new HashMap<>();
    private Map<Integer, Account> accounts = new HashMap<>();
    private List<Transaction> transactions = new ArrayList<>();
    private int nextAccountId = 1;
    private int nextTransactionId = 1;

    public BankSystem() {
        DatabaseManager.initDatabase();
        seedData();
    }

    private void seedData() {
        // 10 CUSTOMERS
        String[][] users = {
            {"ukhona", "1234", "Ukhona Bubi"},
            {"thabo", "5678", "Thabo Molefe"},
            {"lerato", "9999", "Lerato Dube"},
            {"sello", "0000", "Sello Ramaphosa"},
            {"nomsa", "1111", "Nomsa Mokoena"},
            {"jaco", "2222", "Jaco van Wyk"},
            {"zandi", "3333", "Zandi Nkosi"},
            {"mpho", "4444", "Mpho Letsoalo"},
            {"tebogo", "5555", "Tebogo Mashigo"},
            {"kagiso", "6666", "Kagiso Rabada"}
        };

        for (String[] u : users) {
            Customer c = new Customer(u[0], u[1]);
            c.setName(u[2]);
            CustomerDAO.save(c);
            customers.put(u[0], c);
        }

        // GIVE ukhona P5000
        Customer ukhona = customers.get("ukhona");
        if (ukhona != null) {
            SavingsAccount acc = new SavingsAccount();  // Use concrete
            acc.setId(nextAccountId++);
            acc.deposit(5000.0);
            AccountDAO.save(acc, ukhona.getId());
            ukhona.addAccount(acc);
            accounts.put(acc.getId(), acc);
        }
    }

    public Customer login(String username, String password) {
        Customer c = customers.get(username);
        if (c != null && c.authenticate(password)) {
            c.setAccounts(AccountDAO.findByCustomerId(c.getId()));
            return c;
        }
        return null;
    }

    public void recordTransaction(int accountId, String type, double amount) {
        transactions.add(new Transaction(nextTransactionId++, accountId, type, amount));
    }

    public List<Transaction> getTransactionsForAccount(int accountId) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getAccountId() == accountId) result.add(t);
        }
        return result;
    }

    public Account getAccount(int id) { return accounts.get(id); }
}
