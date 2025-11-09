package servlet;

import db.DBConnection;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        String email = req.getParameter("email");
        String pass = req.getParameter("password");
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String role = rs.getString("role");
                HttpSession session = req.getSession();
                session.setAttribute("userId", rs.getInt("id"));
                session.setAttribute("role", role);
                if (role.equals("admin"))
                    res.sendRedirect("admin");
                else
                    res.sendRedirect("studentDashboard");
            } else {
                res.getWriter().println("<script>alert('Invalid Login');window.location='login.html';</script>");
            }
        } catch (Exception e) {
            res.getWriter().println("<script>alert('Login Error');window.location='login.html';</script>");
        } finally {
            DBConnection.closeConnection(conn);
        }
    }
}
