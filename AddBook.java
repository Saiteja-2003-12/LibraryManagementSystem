package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/add")
public class AddBook extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException, ServletException{
		PrintWriter out=res.getWriter();
		int id=Integer.parseInt(req.getParameter("id"));
		String title=req.getParameter("title");
		String author=req.getParameter("author");
		double price=Double.parseDouble(req.getParameter("price"));
		int pages=Integer.parseInt(req.getParameter("nop"));
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 Connection con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/library_system_management?user=root&password=root");
			 PreparedStatement ps=con.prepareStatement("INSERT INTO books_details VALUES(?,?,?,?,?)");
			 ps.setInt(1, id);
			 ps.setString(2,title);
			 ps.setString(3, author);
			 ps.setDouble(4, price);
			 ps.setInt(5, pages);
			 ps.executeUpdate();
			 out.println("<h1>Book is added</h1>");
			 RequestDispatcher rd=req.getRequestDispatcher("Add Book.html");
			 rd.include(req, res);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();}
		}
		protected void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException{
			 res.sendRedirect("addBook.html");
		
	}

}
