package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignUp extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String name = req.getParameter("name");
        long number = Long.parseLong(req.getParameter("number"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/library_system_management",
                    "root",
                    "root"
            );

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO hr (email, password, name, number) VALUES (?, ?, ?, ?)"
            );

            ps.setString(1, email);
            ps.setString(2, password);
            ps.setString(3, name);
            ps.setLong(4, number);

            int result = ps.executeUpdate();

            if (result > 0) {
                res.sendRedirect("Login.html");
            } else {
                pw.println("<h2>Signup Unsuccessful</h2>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
        }
    }
}


