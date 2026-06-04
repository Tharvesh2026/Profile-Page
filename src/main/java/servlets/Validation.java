package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.sql.*;


//@WebServlet("/validateForm")
public class Validation extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		String uname = request.getParameter("username");
		String pwd = request.getParameter("password");
		System.out.println("Login: ");
		
		System.out.println("User: "+uname +" trying to login");
		
		PrintWriter sysout = response.getWriter();
		response.setContentType("text/html");
		
		request.setAttribute("username", uname);
		
		if(uname.equals("admin")&&pwd.equals("admin")) {
			RequestDispatcher rd = request.getRequestDispatcher("welcome.jsp");
			rd.forward(request, response);
		}
		else {
			try{		
				Class.forName("com.mysql.cj.jdbc.Driver");
				String url = "jdbc:mysql://localhost:3306/servletdb";
				String dbname = "root";
				String dbpwd = "root";
				Connection con = DriverManager.getConnection(url, dbname, dbpwd);
				Statement db = con.createStatement() ;
				
				ResultSet res = db.executeQuery ("select * from users");
				
				System.out.println(res);
				int stat = 0;
				while(res.next()) {
					String unameString = res.getString("username");
					String pwdString = res.getString("password");
					
					if (uname.equals(unameString)&&pwd.equals(pwdString)) {
						RequestDispatcher rd = request.getRequestDispatcher("welcome.jsp");
						rd.forward(request, response);
						
						stat = 1; 
					}
					
				}
				if(stat == 0 ) {
					RequestDispatcher rd = request.getRequestDispatcher("index.html");
					rd.include(request, response);
					sysout.println("<mute> User Not Found, Try again </muted>");
				}
			}
			catch (ClassNotFoundException e) {
				System.out.println(e);
				sysout.println(e);
			}
			catch(SQLException e) {
				System.out.println(e);
				sysout.println(e);
			}finally {
				sysout.close();
			}
		}
	}

	

}
