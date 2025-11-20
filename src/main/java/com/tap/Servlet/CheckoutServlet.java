package com.tap.Servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
// import jakarta.servlet.annotation.WebServlet; // REMOVE THIS LINE
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @WebServlet("/checkout") // REMOVE THIS LINE
public class CheckoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // This servlet simply forwards the user to the checkout page.
        // The AuthenticationFilter should ensure that only logged-in users can reach this.
        request.getRequestDispatcher("checkout.jsp").forward(request, response);
    }
}

