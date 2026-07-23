package com.mycompany.moviestore;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;

@WebServlet("/testdb")
public class TestConnectionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Connection conn = DBConnection.getConnection();

            out.println("<h1>Database Connected Successfully!</h1>");

            conn.close();

        } catch (Exception e) {
            out.println("<h1>Connection Failed</h1>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
    }
}