package com.jsp;

import java.io.IOException;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class Sample extends GenericServlet {
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

		System.out.println("welcome to servlet class");
	}
	}


