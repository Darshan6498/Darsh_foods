package com.tap.Servlet;

import java.io.IOException;

import com.tap.model.User;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// This filter protects all pages except the ones specified in the urlPatterns
@WebFilter(urlPatterns = { "/*" })
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false); // Do not create a new session if one does not exist

        String requestURI = httpRequest.getRequestURI();

        // Allow access to login, register, and static resources without authentication
        boolean isLoginPage = requestURI.endsWith("login.jsp") || requestURI.endsWith("login");
        boolean isRegisterPage = requestURI.endsWith("register.jsp") || requestURI.endsWith("register");
        boolean isStaticResource = requestURI.startsWith(httpRequest.getContextPath() + "/css/") || 
                                   requestURI.startsWith(httpRequest.getContextPath() + "/images/");

        if (isLoginPage || isRegisterPage || isStaticResource) {
            chain.doFilter(request, response); // Allow the request to proceed
            return;
        }

        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);

        if (isLoggedIn) {
            // If the user is logged in, allow the request to proceed
            chain.doFilter(request, response);
        } else {
            // If the user is not logged in, redirect to the login page
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }
}

