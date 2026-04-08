package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/login")
public class LogIn extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email=req.getParameter("email");
		String password=req.getParameter("Password");
		PrintWriter pw=res.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		      Connection con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/library_system_management?user=root&password=root");
		      PreparedStatement ps = con.prepareStatement("SELECT * FROM hr WHERE email=?");
		      ps.setString(1,email);
		      ResultSet rs=ps.executeQuery();
		      if(rs.next()) {
		    	  String dbpassword=rs.getString("Password");
		    	  String name=rs.getString("name");
		    	  HttpSession session=req.getSession();
		    	  session.setAttribute("name", name);
		    	  session.setAttribute("dbpassword", password);
		    	  session.setAttribute("email", email);
		    	  if(dbpassword.equals(password)) {
		    		 RequestDispatcher rd=req.getRequestDispatcher("/home");
		    		 rd.forward(req, res);
		    				    	  }else {
		    		  RequestDispatcher rd=req.getRequestDispatcher("Login.html");
		    		  pw.println("<h1>Invalid Password</h1>");
		    		   rd.include(req, res); 
		    	  }
		      }
		    	  else {
		    		  RequestDispatcher rd=req.getRequestDispatcher("Login.html");
		    		  pw.println("<h1>Invalid Email</h1>");
		    		   rd.include(req, res); 
		    		  
		    	  }
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
