package servlet;

import db.DBConnection;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class StudentDashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        
        HttpSession session = req.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        
        if (userId == null) {
            res.sendRedirect("login.html");
            return;
        }
        
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT s.*, u.name FROM students s JOIN users u ON s.user_id = u.id WHERE s.user_id = ?"
            );
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            
            out.println("<html><head><title>Student Dashboard</title><link rel='stylesheet' href='style.css'></head><body>");
            out.println("<div class='glass-box'><h2>Student Dashboard</h2>");
            
            if (rs.next()) {
                String name = rs.getString("name");
                String course = rs.getString("course");
                String year = rs.getString("year");
                String phone = rs.getString("phone");
                String address = rs.getString("address");
                String status = rs.getString("status");
                
                out.println("<h3>Welcome, " + name + "</h3>");
                out.println("<p><strong>Course:</strong> " + course + "</p>");
                out.println("<p><strong>Year:</strong> " + year + "</p>");
                out.println("<p><strong>Phone:</strong> " + phone + "</p>");
                out.println("<p><strong>Address:</strong> " + address + "</p>");
                out.println("<p><strong>Status:</strong> <span style='color:" + 
                    (status.equals("approved") ? "green" : status.equals("rejected") ? "red" : "orange") + 
                    ";'>" + status.toUpperCase() + "</span></p>");
            } else {
                out.println("<p>No registration found. Please register first.</p>");
                out.println("<a href='student.html'><button>Register Now</button></a>");
            }
            
            out.println("<br><a href='index.html'><button>Logout</button></a>");
            out.println("</div></body></html>");
        } catch (Exception e) {
            out.println("<h3>Error loading dashboard</h3>");
        } finally {
            DBConnection.closeConnection(conn);
        }
    }
}