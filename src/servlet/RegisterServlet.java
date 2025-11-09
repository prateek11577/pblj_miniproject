package servlet;

import db.DBConnection;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)");
            ps.setString(1, req.getParameter("name"));
            ps.setString(2, req.getParameter("email"));
            ps.setString(3, req.getParameter("password"));
            ps.setString(4, "student");
            ps.executeUpdate();
            out.println("<script>alert('Registered Successfully!');window.location='login.html';</script>");
        } catch (Exception e) {
            out.println("<script>alert('Registration failed');window.location='register.html';</script>");
        } finally {
            DBConnection.closeConnection(conn);
        }
    }
}
