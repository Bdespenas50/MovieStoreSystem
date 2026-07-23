package com.mycompany.moviestore;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        String email = request.getParameter("email");
        String password = request.getParameter("password");


        Customer customer = CustomerDB.getCustomer(email, password);


        if(customer != null) {

            HttpSession session = request.getSession();

            session.setAttribute("customer", customer);

            response.sendRedirect("movies");

        } else {

            response.sendRedirect("login.jsp");

        }

    }
}