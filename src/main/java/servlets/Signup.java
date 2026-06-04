package servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Servlet implementation class Signup
 */
public class Signup extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter sysout = response.getWriter();
		response.setContentType("text/html");
		try{
			String uname =  request.getParameter("username");
	 		String pwd = request.getParameter("password");
	 		String cPwd = request.getParameter("confirmPassword");
//			sysout.println(uname +"\n"+ pwd +"\n"+ cPwd);
			
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/servletdb";
			String username = "root";
			String password = "root"; // Replace with your actual password
			Connection con = DriverManager.getConnection(url, username, password);
			Statement db = con.createStatement() ;
			
			int res = db.executeUpdate("insert into users (username, password, confirmPassword) "
					+ "value('"+uname+"', '"+pwd+"','"+cPwd+"')");
			
			RequestDispatcher rd = request.getRequestDispatcher("index.html");
			rd.forward(request, response);
			response.sendRedirect("index.html");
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
