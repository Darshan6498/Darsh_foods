package com.tap.Servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // Get session if it exists, but don't create a new one.
        
        if (session != null) {
            session.invalidate(); // Invalidate the session, effectively logging the user out.
        }
        
        // Redirect the user back to the login page
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}

