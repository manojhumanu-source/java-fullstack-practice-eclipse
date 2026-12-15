
package com.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/P")
public class Passenger extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String p_name = req.getParameter("name");
        String s_name = req.getParameter("source");
        String Dest_name = req.getParameter("destination");
        String tickets = req.getParameter("Number of tickets");
        String Type = req.getParameter("Ticket Type");

        int n_tickets = Integer.parseInt(tickets);

        int total_amount = 0;
        int AC_amount = 1500;
        int Non_Ac_amount = 700;

        if (Type.equals("AC")) {
            total_amount = total_amount + AC_amount * n_tickets;
        } else if (Type.equals("NON_AC")) {
            total_amount = total_amount + Non_Ac_amount * n_tickets;
        }

        resp.setContentType("text/html");
        resp.setCharacterEncoding("UTF-8");

        PrintWriter writer = resp.getWriter();

        writer.println("<html>");
        writer.println("<head><title>Passenger Details</title></head>");
        writer.println("<body>");

        writer.println("<h1>Passenger Credentials</h1>");
        writer.println("<h2>Name: " + p_name + "</h2>");
        writer.println("<h2>Source: " + s_name + "</h2>");
        writer.println("<h2>Destination: " + Dest_name + "</h2>");
        writer.println("<h2>Number of tickets: " + n_tickets + "</h2>");
        writer.println("<h2>Ticket Type: " + Type + "</h2>");
        writer.println("<h2>Total Amount: Rs. " + total_amount + "</h2>");

        writer.println("</body>");
        writer.println("</html>");
    }
}
