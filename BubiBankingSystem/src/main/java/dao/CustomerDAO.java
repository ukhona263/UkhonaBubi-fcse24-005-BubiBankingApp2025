package dao;

import model.Customer;
import java.sql.*;
import java.util.ArrayList;

public class CustomerDAO {
    public static void save(Customer customer) {
        String sql = "INSERT OR REPLACE INTO customers(username, password, name) VALUES(?, ?, ?)";
        try (Connection conn = DatabaseManager.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, customer.getUsername());
            pstmt.setString(2, customer.getPassword());
            pstmt.setString(3, customer.getName());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Save customer failed: " + e.getMessage());
        }
    }

    public static Customer findByUsername(String username) {
        String sql = "SELECT * FROM customers WHERE username = ?";
        try (Connection conn = DatabaseManager.connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Customer c = new Customer(rs.getString("username"), rs.getString("password"));
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                return c;
            }
        } catch (SQLException e) {
            System.out.println("Find failed: " + e.getMessage());
        }
        return null;
    }
}
