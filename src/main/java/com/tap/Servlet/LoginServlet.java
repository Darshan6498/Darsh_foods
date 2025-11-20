package com.tap.Servlet;

import java.io.IOException;
import com.tap.DAOimpl.DAOUserImpl;
import com.tap.model.User;
import jakarta.servlet.ServletException;
// import jakarta.servlet.annotation.WebServlet; // REMOVE THIS LINE
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// @WebServlet("/login") // REMOVE THIS LINE
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        DAOUserImpl daoUser = new DAOUserImpl();
        User user = daoUser.getUser(username, password); 

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            response.sendRedirect(request.getContextPath() + "/home");
        } else {
            request.setAttribute("errorMessage", "Invalid username or password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}

