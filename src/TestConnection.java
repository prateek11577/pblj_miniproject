import db.DBConnection;
import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();

            if (conn != null) {
                System.out.println("✅ Connected successfully to MySQL database!");
            } else {
                System.out.println("❌ Connection failed!");
            }

            // Remove or comment this line ↓
            // DBConnection.closeConnection(conn);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
