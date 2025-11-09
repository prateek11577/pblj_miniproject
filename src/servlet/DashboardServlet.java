package servlet;

import db.DBConnection;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class DashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT s.id, u.name, s.course, s.year, s.status FROM students s JOIN users u ON s.user_id=u.id");

            out.println("<html><head><title>Admin Dashboard</title><link rel='stylesheet' href='style.css'></head><body>");
            out.println("<div class='glass-box'><h2>Admin Dashboard</h2>");
            out.println("<table border='1' style='width:100%;background:rgba(255,255,255,0.5);border-radius:10px;'>");
            out.println("<tr><th>Name</th><th>Course</th><th>Year</th><th>Status</th><th>Action</th></tr>");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String course = rs.getString("course");
                String year = rs.getString("year");
                String status = rs.getString("status");

                out.println("<tr>");
                out.println("<td>" + name + "</td>");
                out.println("<td>" + course + "</td>");
                out.println("<td>" + year + "</td>");
                out.println("<td>" + status + "</td>");
                out.println("<td>");
                if (status.equals("pending")) {
                    out.println("<form action='approve' method='post' style='display:inline;'>");
                    out.println("<input type='hidden' name='id' value='" + id + "'>");
                    out.println("<button type='submit'>Approve</button></form>");
                    out.println("<form action='reject' method='post' style='display:inline;'>");
                    out.println("<input type='hidden' name='id' value='" + id + "'>");
                    out.println("<button type='submit'>Reject</button></form>");
                } else {
                    out.println(status.toUpperCase());
                }
                out.println("</td></tr>");
            }

            out.println("</table></div></body></html>");
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        } finally {
            DBConnection.closeConnection(conn);
        }
    }
}
