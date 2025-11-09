package servlet;

import db.DBConnection;
import java.io.*;
import java.sql.*;

public class ApproveServlet {
    public void approveStudent(String studentId) {
        int id = Integer.parseInt(studentId);
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("UPDATE students SET status='approved' WHERE id=?");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            
            if (rows > 0) {
                System.out.println("Student approved successfully");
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
