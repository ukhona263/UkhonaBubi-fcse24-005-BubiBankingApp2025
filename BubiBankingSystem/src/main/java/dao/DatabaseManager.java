package dao;

import java.sql.*;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:bubi_bank.db";

    static {
        try {
            // FORCE LOAD SQLITE DRIVER
            Class.forName("org.sqlite.JDBC");
            System.out.println("SQLite JDBC Driver loaded.");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite JDBC Driver not found!");
            e.printStackTrace();
        }
    }

    public static Connection connect() {
        try {
            return DriverManager.getConnection(DB_URL);
        } catch (SQLException e) {
            System.out.println("DB Connection Failed: " + e.getMessage());
            return null;
        }
    }

    public static void initDatabase() {
        String sql = """
            CREATE TABLE IF NOT EXISTS customers (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT UNIQUE NOT NULL,
                password TEXT NOT NULL,
                name TEXT NOT NULL
            );
            CREATE TABLE IF NOT EXISTS accounts (
                id INTEGER PRIMARY KEY,
                customer_id INTEGER,
                balance REAL DEFAULT 0.0,
                FOREIGN KEY (customer_id) REFERENCES customers(id)
            );
            """;

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Database initialized: customers + accounts tables created.");
        } catch (SQLException e) {
            System.out.println("Init failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        initDatabase();
    }
}



