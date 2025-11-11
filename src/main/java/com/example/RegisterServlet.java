package com.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String email = request.getParameter("email");

        try {
            Connection con = DatabaseConnect.initializeDatabase();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students(name, email) VALUES (?, ?)");
            ps.setString(1, name);
            ps.setString(2, email);

            int i = ps.executeUpdate();
            if (i > 0) {
                out.println("<h2>Registration Successful!</h2>");
            } else {
                out.println("<h2>Registration Failed.</h2>");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}

