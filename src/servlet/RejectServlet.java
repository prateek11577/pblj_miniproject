package servlet;

import db.DBConnection;
import java.io.*;
// Servlet imports removed - add servlet-api.jar to classpath to restore
import java.sql.*;

public class RejectServlet {
    public void rejectStudent(String studentId) throws IOException {
        int id = Integer.parseInt(studentId);

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE students SET status='rejected' WHERE id=?");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student rejected successfully");
            } else {
                System.out.println("Student not found");
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            DBConnection.closeConnection(conn);
        }
    }
}
