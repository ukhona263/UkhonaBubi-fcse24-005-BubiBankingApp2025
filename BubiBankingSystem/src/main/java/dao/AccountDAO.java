package dao;

import model.*;
import java.sql.*;
import java.util.ArrayList;

public class AccountDAO {
    public static void save(Account account, int customerId) {
        String sql = "INSERT OR REPLACE INTO accounts(id, customer_id, balance) VALUES(?, ?, ?)";
        try (Connection conn = DatabaseManager.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, account.getId());
            pstmt.setInt(2, customerId);
            pstmt.setDouble(3, account.getBalance());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Save account failed: " + e.getMessage());
        }
    }

    public static ArrayList<Account> findByCustomerId(int customerId) {
        ArrayList<Account> accounts = new ArrayList<>();
        String sql = "SELECT * FROM accounts WHERE customer_id = ?";
        try (Connection conn = DatabaseManager.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, customerId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                SavingsAccount a = new SavingsAccount();
                a.setId(rs.getInt("id"));
                a.setBalance(rs.getDouble("balance"));
                accounts.add(a);
            }
        } catch (SQLException e) {
            System.out.println("Find accounts failed: " + e.getMessage());
        }
        return accounts;
    }
}
