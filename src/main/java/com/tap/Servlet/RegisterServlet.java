package com.tap.Servlet;

import java.io.IOException;
import com.tap.DAOimpl.DAOUserImpl;
import com.tap.model.User;
import jakarta.servlet.ServletException;
// import jakarta.servlet.annotation.WebServlet; // REMOVE THIS LINE
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @WebServlet("/register") // REMOVE THIS LINE
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String role = "Customer"; // Assign a default role for all new sign-ups

        User newUser = new User(username, password, email, phone, address, role);
        DAOUserImpl daoUser = new DAOUserImpl();
        daoUser.addUser(newUser);

        // After registering, redirect the user to the login page so they can sign in
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}

