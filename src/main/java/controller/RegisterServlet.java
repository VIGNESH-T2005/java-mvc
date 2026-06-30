package controller;
import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException{
		
		String getName=req.getParameter("username");
		String getEmail=req.getParameter("email");
		String getPassword=req.getParameter("password");
		
		System.out.println(getName);	
		System.out.println(getEmail);
		System.out.println(getPassword);
	}
	

}
