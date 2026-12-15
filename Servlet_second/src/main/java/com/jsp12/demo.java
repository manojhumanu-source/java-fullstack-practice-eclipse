package com.jsp12;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/m")
public class demo extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

		String name = req.getParameter("name");
		int age = Integer.parseInt(req.getParameter("age"));
		    int contact   = Integer.parseInt(req.getParameter("contact"));
		PrintWriter writer = res.getWriter();
		
		writer.print("<html><body>");
		writer.print("<h1> name:"+name+"</h1>");
		writer.print("<h1> age:"+age+"</h1>");
		writer.print("<h1> contact:"+contact+"</h1>");
		writer.print("</body></html>");
		
		System.out.println("Name of person = "+name);
		System.out.println("age of person ="+age);
		System.out.println("contact of person ="+contact);
		}


		
	}


