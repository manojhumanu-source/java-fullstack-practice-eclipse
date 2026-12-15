package com.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/s")
public class Student extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String uname = req.getParameter("username");
		String pass = req.getParameter("password");
		
		if(uname.equals("admin")&&pass.equals("admin@123")) {
			RequestDispatcher requestDispatcher = req.getRequestDispatcher("homepahe.html");
			requestDispatcher.forward(req, resp);
		}
		else {
			PrintWriter writer = resp.getWriter();
			writer.print("<h1>enter valid credentials </h1>");
			RequestDispatcher requestDispatcher = req.getRequestDispatcher("login.html");
			requestDispatcher.include(req, resp);
		}
	}

}
