package com.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/s1")
public class student2 extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String	name=req.getParameter("name");
		String email = req.getParameter("email");
		String clg = req.getParameter("clg");
		
		PrintWriter writer = resp.getWriter();
		writer.print("<html><body>");
		writer.print("<h1>name:"+name+"</h1>");
		writer.print("<h1>email:"+email+"</h1>");
		writer.print("<h1>clg:"+clg+"</h1>");
		writer.print("</html></body>");
		
	}

}
