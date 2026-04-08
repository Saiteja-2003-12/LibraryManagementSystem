package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class HomePage extends HttpServlet {
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

//	   String name=req.getParameter("name");
	    PrintWriter out = res.getWriter();
	    out.println("<html><body>");
	   
	    HttpSession session=req.getSession();
	    String name1=(String) session.getAttribute("name");
	    String password=(String) session.getAttribute("password");
	    String email=(String) session.getAttribute("email");
	    out.println("<h1>Hi....."+name1+"</h1>");
	    out.println("<h1>your password is: "+password+"</h1>");
	    out.println("<h1>your email is: "+email+"</h1>");
	    out.println("<a href='Add Book.html'><button>Add Book</button></a><br><br>");
	    out.println("<a href='Display Book By Id.html'><button>Display Book By Id</button></a><br><br>");
	    out.println("<a href='Rename Book By Id.html'><button>Rename Book By Id</button></a>");
	    out.println("<a href='display_all'><button>DisplayAll</button></a>");
	    out.println("<a href='Update Book By Id.html'><button>Update Book By Id</button></a>");
	    out.println("</html></body>");

	   
	}

}
