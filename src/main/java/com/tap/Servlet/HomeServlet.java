package com.tap.Servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOimpl.DAORestaurantImpl;
import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
// import jakarta.servlet.annotation.WebServlet; // REMOVE THIS LINE
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @WebServlet("/home") // REMOVE THIS LINE
public class HomeServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        // ... existing code ...
		RestaurantDAO daoImpl=new DAORestaurantImpl();
		List<Restaurant> allRestaurant=daoImpl.getAllRestaurants();
		req.setAttribute("allRestaurant", allRestaurant);
		RequestDispatcher rd=req.getRequestDispatcher("restaurant.jsp");
		rd.forward(req,res);
	}
}
