package db;
import java.sql.*;

public class DBConnection {
    private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                // Load MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Connect to MySQL (edit user/password if needed)
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb?useSSL=false",
                    "root",
                    "1234"
                );

                System.out.println("✅ Connected to MySQL successfully!");
            }
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }

    public static void closeConnection(Connection conn) {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("🔒 Connection closed successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
