package library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class LibraryDB {
    private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                String url = "jdbc:mysql://localhost:3306/library_db?serverTimezone=UTC";
                String user = "root";
                String password = "123258"; // ⚠️ Replace with your real MySQL root password

                conn = DriverManager.getConnection(url, user, password);
            }
        } catch (SQLException e) {
            System.err.println("❌ Failed to connect to database: " + e.getMessage());
        }
        return conn;
    }
}