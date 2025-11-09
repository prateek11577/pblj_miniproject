package servlet;

import db.DBConnection;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class StudentRegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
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
                "INSERT INTO students(user_id, course, year, phone, address, status) VALUES(?,?,?,?,?,?)"
            );
            ps.setInt(1, userId);
            ps.setString(2, req.getParameter("course"));
            ps.setString(3, req.getParameter("year"));
            ps.setString(4, req.getParameter("phone"));
            ps.setString(5, req.getParameter("address"));
            ps.setString(6, "pending");
            
            ps.executeUpdate();
            out.println("<script>alert('Registration Submitted Successfully!');window.location='student.html';</script>");
        } catch (Exception e) {
            out.println("<script>alert('Registration failed');window.location='student.html';</script>");
        } finally {
            DBConnection.closeConnection(conn);
        }
    }
}