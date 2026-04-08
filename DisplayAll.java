package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/display_all")
public class DisplayAll extends HttpServlet{
	    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
	        res.setContentType("text/html");
	        PrintWriter out = res.getWriter();

	        out.println("<html><body><h1>All Books</h1>");

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/library_system_management",
	                    "root",
	                    "root"
	            );

	            String query = "SELECT * FROM books_details";
	            PreparedStatement ps = con.prepareStatement(query);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                do {
	                    int book_id = rs.getInt("id");
	                    String book_name = rs.getString("title");
	                    String book_author = rs.getString("author");
	                    double book_price = rs.getDouble("price");
	                    int book_pages = rs.getInt("no.of.pages"); // or pages if your column is pages
	                    out.println("<div style='border:1px solid #ccc; padding:10px; margin:10px;'>");
	                    out.println("<p><b>ID:</b> " + book_id + "</p>");
	                    out.println("<p><b>Name:</b> " + book_name + "</p>");
	                    out.println("<p><b>Author:</b> " + book_author + "</p>");
	                    out.println("<p><b>Price:</b> " + book_price + "</p>");
	                    out.println("<p><b>No Of Pages:</b> " + book_pages + "</p>");

	                    out.println("<form action='delete' method='get'>");
	                    out.println("<input type='hidden' name='id' value='" + book_id + "'>");
	                    out.println("<button type='submit'>Delete</button>");
	                    out.println("</form>");
	                    out.println("<form action='update' method='get'>");
	                    out.println("<input type='hidden' name='id' value='" + book_id + "'>");
	                    out.println("<button type='submit'>update</button>");
	                    out.println("</form>");

	                    out.println("</div>");

	                } while (rs.next());
	            } else {
	                out.println("<h3>No books available</h3>");
	            }

	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	            out.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
	        }

	        out.println("</body></html>");
	    }

	}

