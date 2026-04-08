package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DisplayBookById extends HttpServlet {
	protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException{
		int id=Integer.parseInt(req.getParameter("id"));
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Hospital?user=root&password=root");
			PreparedStatement ps=con.prepareStatement("SELECT * FROM book WHERE Id=?");
			ps.executeUpdate();
			PrintWriter pw=res.getWriter();
			
			pw.println("<h1>removed Successfully</h1>");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
	
	}
}
